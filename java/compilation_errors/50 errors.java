 // === Sample 001 ===
public class Sample001 {
    public static void main(String[] args) {
        int number = "100"; // خطأ: لا يمكن إسناد String إلى int
        System.out.println(numbr); // خطأ: متغير غير معرف
    }
}

// === Sample 002 ===
public class Sample002 {
    public static void main(String[] args) {
        String text;
        System.out.println(text.length()); // خطأ: المتغير غير مهيأ قبل الاستخدام
        text = null;
        System.out.println(text.toUpper()); // خطأ: لا توجد دالة باسم toUpper
    }
}

// === Sample 003 ===
public class Sample003 {
    public static void main(String[] args) {
        int[] arr = new int[5];
        arr[2] = 10; // استخدام صحيح داخل حدود المصفوفة
        System.out.println(array); // خطأ ترجمة: المتغير "array" غير معرف
    }
}


// === Sample 004 ===
public class Sample004 {
    public static void main(String[] args) {
        System.out.println("Hello"
    } // خطأ: قوس الإغلاق مفقود، ونقطة فاصلة مفقودة
}


/// === Sample 005 ===
public class Sample005 {
    public static void main(String[] args) {
        int x = 10;
        if (x = 5) { // خطأ: استخدام = بدل ==
            System.out.println("Match");
        }
    }
}/ === Sample 006 ===
public class Sample006 {
    public static void main(String[] args) {
        int result = add(5, 3); // خطأ: الدالة add غير معرفة
        System.out.println(result);
    }
}

// === Sample 007 ===
public class Sample007 {
    public static void main(String[] args) {
        String s = "Java";
        char c = s.charAt(4); // خطأ منطقي: خارج النطاق، لكن لا يسبب خطأ ترجمة
        System.out.println(c.toString()); // خطأ: char لا يحتوي على toString()
    }
}

// === Sample 008 ===
public class Sample008 {
    public static void main(String[] args) {
        int x = 5
        int y = 10; // خطأ: نقطة فاصلة مفقودة بعد x
        System.out.println(x + y);
    }
}

// === Sample 009 ===
public class Sample009 {
    public static void main(String[] args) {
        String name = "Alanoud";
        System.out.println(Name); // خطأ: التسمية حساسة لحالة الأحرف
    }
}

// === Sample 010 ===
public class Sample010 {
    public static void main(String[] args) {
        System.out.println("Hello);
        System.out.println("Alanoud"); // خطأ: علامة اقتباس ناقصة في السطر الأول
    }
}

// === Sample 011 ===
public class Sample011 {
    public static void main(String[] args) {
        int x = "5"; // خطأ: لا يمكن إسناد String إلى int
        System.out.println(x + y); // خطأ: المتغير y غير معرف
    }
}

// === Sample 012 ===
public class Sample012 {
    public static void main(String[] args) {
        int a = 10;
        if (a > 5) // خطأ: لا يوجد أقواس للجملة الشرطية
            System.out.println("OK")
    }
}

// === Sample 013 ===
public class Sample013 {
    public static void main(String[] args) {
        String s = "Java";
        System.out.println(s.toLowercase()); // خطأ: الدالة اسمها toLowerCase وليس toLowercase
        System.out.println(S); // خطأ: المتغير S غير معرف (حالة الأحرف)
    }
}

// === Sample 014 ===
public class Sample014 {
    public static void main(String[] args) {
        int[] arr = new int[3];
        arr[0] = 1;
        arr[1] = 2;
        arr[2] = 3;
        System.out.println(arrr); // خطأ ترجمة: المتغير "arrr" غير معرف
    }
}

// === Sample 015 ===
  }public class Sample015 {
    public static void main(String[] args) {
        int x = 5;
        int y = 10
        System.out.println(x + y); // خطأ: نقطة فاصلة مفقودة بعد y
   }
}


// === Sample 016 ===
public class Sample016 {
    public static void main(String[] args) {
        String name = "Alanoud";
        System.out.println(name.length); // خطأ: يجب استخدام () مع الدالة length
        System.out.println(name.toUpper); // خطأ: الدالة يجب أن تكون toUpperCase()
    }
}

// === Sample 017 ===
public class Sample017 {
    public static void main(String[] args) {
        int x = 10;
        if x > 5 { // خطأ: صيغة if غير صحيحة
            System.out.println("Yes");
        }
    }
}

// === Sample 018 ===
public class Sample018 {
    public static void main(String[] args) {
        int result = multiply(3, 4); // خطأ: الدالة multiply غير معرفة
        System.out.println(Result); // خطأ: المتغير Result غير معرف (حالة الأحرف)
    }
}

// === Sample 019 ===
public class Sample019 {
    public static void main(String[] args) {
        String s = "hello";
        char c = s.charAt(1);
        System.out.println(c.toString()); // خطأ: char لا يحتوي على toString()
    }
}

// === Sample 020 ===
public class Sample020 {
    public static void main(String[] args) {
        int x = 5;
        int y = "10"; // خطأ: لا يمكن إسناد String إلى int
        System.out.println(x + y);
    }

// === Sample 021 ===
public class Sample021 {
    public static void main(String[] args) {
        int number = "Ten"; // خطأ ترجمة: محاولة إسناد نص إلى متغير من نوع int
        System.out.println(number);
    }
}


// === Sample 022 ===
public class Sample022 {
    public static void main(String[] args) {
        boolean flag = 1; // ❌ خطأ ترجمة: لا يمكن إسناد عدد صحيح إلى متغير من نوع boolean
        System.out.println(flag);
    }
}


// === Sample 023 ===
public class Sample023 {
    public static void main(String[] args) {
        int a = 5 // ❌ خطأ ترجمة: مفقود الفاصلة المنقوطة في نهاية السطر
        System.out.println(a);
    }
}


// === Sample 024 ===
public class Sample024 {
    public static void main(String[] args) {
        String s = "Java";
        System.out.println(s.charAt()); // خطأ: الدالة charAt تحتاج معامل
    }
}

// === Sample 025 ===
public class Sample025 {
    public static void main(String[] args) {
        int x = 5;
        int y = 10;
        System.out.println(x + y // خطأ: قوس الإغلاق مفقود
    }
}

// === Sample 026 ===
public class Sample026 {
    public static void main(String[] args) {
        int x = 5;
        if (x == 5) {
            System.out.println("Five");
        else // خطأ: else يجب أن يكون بعد إغلاق if
            System.out.println("Not Five");
    }
}

// === Sample 027 ===
public class Sample027 {
    public static void main(String[] args) {
        String s = "test";
        System.out.println(s.substring(1, "3")); // خطأ: النوع الثاني يجب أن يكون int
    }
}

// === Sample 028 ===
public class Sample028 {
    public static void main(String[] args) {
        int x = 5;
        int y = 10;
        int z = x + y;
        System.out.println(Z); // خطأ: Z غير معرف (حالة الأحرف)
    }
}

// === Sample 029 ===
public class Sample029 {
    public static void main(String[] args) {
        int x = 5;
        int y = 10;
        int sum = x + y
        System.out.println(sum); // خطأ: نقطة فاصلة مفقودة
    }
}

// === Sample 030 ===
public class Sample030 {
    public static void main(String[] args) {
        String s = "Java";
        System.out.println(s.length); // خطأ: يجب استخدام () مع length
        System.out.println(s.toLowercase()); // خطأ: اسم الدالة غير صحيح
    }

// === Sample 031 ===
public class Sample031 {
    public static void main(String[] args) {
        int x = 5;
        if (x > 3)
            System.out.println("Yes");
        else
            System.out.println("No"
    }
}

// === Sample 032 ===
public class Sample032 {
    public static void main(String[] args) {
        int x = 5;
        int y = 10;
        int result = x + y;
        System.out.println(resultt); // خطأ: المتغير غير معرف
    }
}

// === Sample 033 ===
public class Sample033 {
    public static void main(String[] args) {
        String s = "Java";
        System.out.println(s.charAt("2")); // خطأ: النوع يجب أن يكون int
    }
}

// === Sample 034 ===
public class Sample034 {
    public static void main(String[] args) {
        int x = 5;
        int y = 10;
        int z = x + y;
        System.out.println(z;
    }
}

// === Sample 035 ===
public class Sample035 {
    public static void main(String[] args) {
        int x = 5;
        int y = 10;
        int z = x + y;
        System.out.println("Sum is: " + Z); // خطأ: Z غير معرف (حالة الأحرف)
    }
}

// === Sample 036 ===
public class Sample036 {
    public static void main(String[] args) {
        int x = 5;
        int y = 10;
        int z = x + y;
        System.out.println("Result: " + result); // خطأ: result غير معرف
    }
}

// === Sample 037 ===
public class Sample037 {
    public static void main(String[] args) {
        int class = 10; // ❌ خطأ ترجمة: "class" كلمة محجوزة لا يمكن استخدامها كاسم متغير
        System.out.println(class);
    }
}

// === Sample 038 ===
public class Sample038 {
    public class InnerClass // ❌ خطأ ترجمة: مفقود الجسم {} للصنف الداخلي
    int x = 5;
}


=== Sample 039 ===
public class Sample039 {
    public static void main(String[] args) {
        printMessage("Hello"); // ❌ خطأ ترجمة: لا توجد دالة باسم "printMessage"
    }
}


// === Sample 040 ===
public class Sample040 {
    public static void main(String[] args) {
        int x = 5;
        int y = 10;
        int z = x + y;
        System.out.println("Sum is: " + z);
        System.out.println("Total: " + total); // خطأ: total غير معرف
    }

// === Sample 041 ===
public class Sample041 {
    public static void main(String[] args) {
        break; // ❌ خطأ ترجمة: لا يمكن استخدام "break" خارج الحلقات أو switch
    }
}


// === Sample 042 ===
public class Sample042 {
    public static void main(String[] args) {
        String name = "Alanoud";
        int result = name * 2; // ❌ خطأ ترجمة: لا يمكن ضرب سلسلة نصية بعدد
        System.out.println(result);
    }
}


// === Sample 043 ===
public class Sample043 {
    public static void main(String[] args) {
        int x = 5;
        int y = "10"; // خطأ: لا يمكن إسناد String إلى int
        System.out.println(x + y); // خطأ: النوع غير متوافق
    }
}

// === Sample 044 ===
public class Sample044 {
    public static void main(String[] args) {
        int x = 5;
        if x == 5 { // خطأ: صيغة if غير صحيحة
            System.out.println("Yes");
        }
    }
}

// === Sample 045 ===
public class Sample045 {
    public static void main(String[] args) {
        StringBuilder sb = StringBuilder("مرحبا"); // ❌ خطأ ترجمة: يجب استخدام "new" لإنشاء الكائن
        System.out.println(sb);
    }
}


// === Sample 046 ===
public class Sample046 {
    public static void main(String[] args) {
        int x = 5;
        String y = "10";
        int result = x + y; // ❌ خطأ ترجمة: لا يمكن جمع int مع String مباشرة
        System.out.println(result);
    }
}

// === Sample 047 ===
public class Sample047 {
    public static void main { // ❌ خطأ ترجمة: مفقودة الأقواس () في تعريف الدالة
        System.out.println("Hello Alanoud");
    }
}

// === Sample 048 ===
public class Sample048  {
    public static void main(String[] args) {
        Sample050 Sample050 = new Sample050(); // ❌ خطأ ترجمة: اسم المتغير يطابق اسم الصنف ويسبب تعارضًا في بعض السياقات
        System.out.println("تم الإنشاء");
    }
}

// === Sample 049 ===
public class Sample049 {
    public static void main(String[] args) {
        return; // ❌ خطأ ترجمة: لا يمكن استخدام return في دالة void بدون سبب منطقي
        System.out.println("لن يتم الوصول لهذا السطر");
    }
}


// === Sample 050 ===
public class Sample050 {
    public static void main(String[] args) {
        boolean result = "Alanoud" > "Aisha"; // ❌ خطأ ترجمة: لا يمكن استخدام > بين سلاسل نصية
        System.out.println(result);
    }
}

