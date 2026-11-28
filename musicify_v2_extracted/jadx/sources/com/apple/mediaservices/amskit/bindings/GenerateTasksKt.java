package com.apple.mediaservices.amskit.bindings;

import A.b;
import A.c;
import A6.m;
import F9.j;
import Fj.t;
import G3.f;
import G4.A;
import Gj.s;
import Gj.w;
import Gj.z;
import H.C1151a;
import J3.J;
import K.C1570y0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.bytedeco.javacpp.tools.Info;
import p020ai.n;
import p042bi.v;
import p042bi.x;
import p178i6.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0002\u001aq\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\u00012\b\b\u0002\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\u0002\u0010\u0011\u001a\u0085\u0001\u0010\u0012\u001a\u00020\u0013*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\u00012\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\u0002\u0010\u0017\u001aN\u0010\u0018\u001a\u00020\u0013*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\u00012\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u001a\u0010\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0002\u001aD\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\u00012\b\b\u0002\u0010\u001c\u001a\u00020\u0001H\u0002\u001aJ\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020 H\u0002\u001a0\u0010!\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u0016H\u0002\u001a\u0014\u0010#\u001a\u00020\u0001*\u00020\u00012\u0006\u0010$\u001a\u00020%H\u0002¨\u0006&"}, d2 = {"templateKey", "", "outer", "cppName", "makeExpectedInfo", "", "Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;", "javaName", "baseName", "inheritedType", "expectedName", "storageType", "Lcom/apple/mediaservices/amskit/bindings/StorageType;", "customCppErrorType", "customJavaErrorType", "extraNames", "", "(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V", "makeTaskAndExpectedInfo", "Lorg/bytedeco/javacpp/tools/Info;", "taskName", "allowCompletable", "", "(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;", "makeGuaranteedTaskInfo", "getLastNamespace", "buildExpectedClass", "errorType", "javaErrorType", "buildTaskBase", "returnType", "externReturnType", "Lcom/apple/mediaservices/amskit/bindings/ErrorType;", "generateCompletableSection", "isGuaranteedSharedPtr", "fixSubsequentIndent", "i", "", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class GenerateTasksKt {
    private static final String buildExpectedClass(String str, String str2, String str3, String str4, StorageType storageType, String str5, String str6) {
        String str7;
        String strL;
        switch (str2) {
            case "String":
                str7 = "@StdString String";
                break;
            case "Integer":
                str7 = "int";
                break;
            case "Byte":
                str7 = "byte";
                break;
            case "Long":
                str7 = "long";
                break;
            case "Boolean":
                str7 = "boolean";
                break;
            case "Double":
                str7 = "double";
                break;
            default:
                str7 = str2;
                break;
        }
        String annotation = storageType.getAnnotation();
        if (l.c(str, "void")) {
            strL = s.l("\n            private native void allocate();\n            public " + str4 + "() { allocate(); }\n            public " + str4 + "(Unit unit) { allocate(); }\n            ");
        } else {
            StringBuilder sbB = m.b("\n            @Name(\"AMSCore::createSharedExpected<", str, ", ", str5, ">\")\n            @SharedPtr\n            private native void allocate(@ByRef(true) ");
            sbB.append(annotation);
            sbB.append(' ');
            sbB.append(str7);
            sbB.append(" value);\n\n\n            public ");
            sbB.append(str4);
            sbB.append('(');
            sbB.append(str2);
            sbB.append(" value) {\n                allocate(value);\n            }\n            ");
            strL = s.l(sbB.toString());
        }
        if (storageType.getIsPointer()) {
            StringBuilder sbC = f.c(strL);
            sbC.append(s.l("\n\n            private native void allocate();\n            public " + str4 + "() { allocate(); }\n        "));
            strL = sbC.toString();
        }
        StringBuilder sb2 = new StringBuilder("\n        ");
        A.c(sb2, l.c(str, "void") ? "import kotlin.Unit;" : "", "\n\n        @Name(\"AMSCore::Expected<", str, ", ");
        A.c(sb2, str5, ">\")\n        @NoOffset\n        @Properties(inherit = com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class)\n        public class ", str4, " extends NativeExpected<");
        sb2.append(str3);
        sb2.append("> {\n            ");
        A.c(sb2, fixSubsequentIndent(strL, 3), "\n\n            @Name(\"AMSCore::createSharedExpectedError<", str, ", ");
        A.c(sb2, str5, ">\")\n            @SharedPtr\n            private native void allocate(@ByRef(true) Error error);\n\n            public ", str4, "(Error error) {\n                allocate(error);\n            }\n\n            @Override\n            @Name(\"has_value\")\n            public native boolean hasValue();\n\n            @Override\n            protected ");
        A.c(sb2, str2, " value() {\n                return takeValue(this);\n            }\n\n            @Namespace(\"\")\n            @Name(\"AMSCore::moveValue<", str, ", ");
        A.c(sb2, str5, ">\")\n            ", annotation, "\n            static protected native\n            @ByVal()\n            ");
        A.c(sb2, str7, " takeValue(@ByRef(true) ", str4, " expected);\n\n            @Override\n            protected native @ByVal ");
        sb2.append(str6);
        sb2.append(" error();\n        }\n    ");
        return s.l(sb2.toString());
    }

    public static /* synthetic */ String buildExpectedClass$default(String str, String str2, String str3, String str4, StorageType storageType, String str5, String str6, int i10, Object obj) {
        if ((i10 & 32) != 0) {
            str5 = "AMSCore::Error";
        }
        String str7 = str5;
        if ((i10 & 64) != 0) {
            str6 = "Error";
        }
        return buildExpectedClass(str, str2, str3, str4, storageType, str7, str6);
    }

    private static final String buildTaskBase(String str, String str2, String str3, StorageType storageType, String str4, String str5, boolean z10, ErrorType errorType) {
        String strC;
        boolean z11 = errorType instanceof ErrorType.GuaranteedTask;
        boolean z12 = false;
        boolean z13 = z11 && (storageType instanceof StorageType.SharedPointer);
        if (z11 && l.c(str2, "void")) {
            z12 = true;
        }
        String str6 = z13 ? "@SharedPtr" : "@ByVal";
        String strC2 = z11 ? J.c('>', "GuaranteedTask<", str3) : J.c('>', "Task<", str3);
        if (errorType instanceof ErrorType.CustomErrorType) {
            strC = C1151a.f(C1151a.h("AMSCore::Task<", str2, ", "), errorType.getErrorString(), '>');
        } else if (l.c(errorType, ErrorType.DefaultError.INSTANCE)) {
            strC = j.c("AMSCore::Task<", str2, ", AMSCore::Error>");
        } else {
            if (!l.c(errorType, ErrorType.GuaranteedTask.INSTANCE)) {
                throw new n();
            }
            strC = J.c('>', "AMSCore::GuaranteedTask<", str2);
        }
        StringBuilder sbB = m.b("\n    import kotlin.coroutines.Continuation;\n    import kotlin.Unit;\n    import android.util.Log;\n\n    @Name(\"", strC, "\")\n    @Properties(inherit = com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class)\n    @Platform(include = {\n        \"AMSKit/Android/library/src/main/cpp/TaskAdaptor.hpp\",\n        \"AMSKit/Android/library/src/main/cpp/CompletableTaskAdaptor.hpp\"})\n    public class ", str, " extends ");
        A.c(sbB, strC2, " {\n        @Name(\"::AMSCore::TaskCallbackAdaptor<", str2, ", ");
        A.c(sbB, errorType.getErrorString(), ">\")\n        static class TaskCallbackAdaptor extends Pointer {\n            @SharedPtr\n            static native TaskCallbackAdaptor make();\n\n            native void then(\n                @Raw NativeCallback callback,\n                @Raw(withEnv = true) Class<NativeCallback> clazz,\n                @ByRef(true) ", str, " task);\n\n            ");
        A.c(sbB, str6, " native ", str5, " get();\n        }\n\n        @Override\n        protected void fromContinuation(Continuation<? super ");
        A.c(sbB, str4, "> continuation) {\n            TaskCallbackAdaptor taskCallbackAdaptor = TaskCallbackAdaptor.make();\n            ", str, " self = this;\n            NativeCallback nativeCallback = new NativeCallback() {\n                @Override\n                public void call() {\n                    try {\n                        ");
        sbB.append(z12 ? "taskCallbackAdaptor.get(); continuation.resumeWith(Unit.INSTANCE);" : "continuation.resumeWith(taskCallbackAdaptor.get());");
        sbB.append("\n                    } finally {\n                        taskCallbackAdaptor.close();\n                        self.close();\n                    }\n                }\n            };\n\n            taskCallbackAdaptor.then(nativeCallback, NativeCallback.class, this);\n        }\n\n        ");
        sbB.append(z10 ? fixSubsequentIndent(generateCompletableSection(str2, str5, str, errorType, z13), 2) : "");
        sbB.append("\n    }\n    ");
        return s.l(sbB.toString());
    }

    public static /* synthetic */ String buildTaskBase$default(String str, String str2, String str3, StorageType storageType, String str4, String str5, boolean z10, ErrorType errorType, int i10, Object obj) {
        if ((i10 & 64) != 0) {
            z10 = false;
        }
        return buildTaskBase(str, str2, str3, storageType, str4, str5, z10, errorType);
    }

    private static final String fixSubsequentIndent(String str, int i10) {
        String strJ0 = v.j0(p425ui.j.n(0, i10), "", "\n", null, new C1570y0(5), 28);
        l.g(str, "<this>");
        return t.F(new z(str), strJ0, null, 62);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence fixSubsequentIndent$lambda$1(int i10) {
        return "    ";
    }

    private static final String generateCompletableSection(String str, String str2, String str3, ErrorType errorType, boolean z10) {
        String strC;
        if (l.c(str2, "void")) {
            strC = "";
        } else {
            strC = z10 ? j.c("@SharedPtr ", str2, " value") : j.c("@ByRef(true) ", str2, " value ");
        }
        StringBuilder sbH = C1151a.h("\n    @Namespace(\"\")\n    @Name(\"::AMSCore::CompletableTaskAdaptor<", str, ", ");
        A.c(sbH, errorType.getErrorString(), ">\")\n    public static class Completable extends Pointer implements ICompletable {\n        @SharedPtr\n        public static native Completable make();\n\n        public native void complete(", strC, ");\n\n        ");
        sbH.append(errorType instanceof ErrorType.GuaranteedTask ? "" : j.c("\n        @Override\n        public void completeError(Error error) {\n            complete(new ", str2, "(error));\n        }\n        "));
        sbH.append("\n\n        @ByVal\n        public native ");
        sbH.append(str3);
        sbH.append(" takeTask();\n    }\n    ");
        return s.l(sbH.toString());
    }

    private static final String getLastNamespace(String str) {
        Collection collectionG0;
        List listH = new Gj.n("::").h(0, str);
        if (listH.isEmpty()) {
            collectionG0 = x.f36258a;
        } else {
            ListIterator listIterator = listH.listIterator(listH.size());
            while (listIterator.hasPrevious()) {
                if (((String) listIterator.previous()).length() != 0) {
                    collectionG0 = v.G0(listH, listIterator.nextIndex() + 1);
                }
            }
            collectionG0 = x.f36258a;
        }
        String[] strArr = (String[]) collectionG0.toArray(new String[0]);
        return strArr[strArr.length - 1];
    }

    public static final void makeExpectedInfo(CollectInfoMaps collectInfoMaps, String cppName, String javaName, String baseName, String inheritedType, String expectedName, StorageType storageType, String str, String str2, String[] extraNames) {
        l.g(collectInfoMaps, "<this>");
        l.g(cppName, "cppName");
        l.g(javaName, "javaName");
        l.g(baseName, "baseName");
        l.g(inheritedType, "inheritedType");
        l.g(expectedName, "expectedName");
        l.g(storageType, "storageType");
        l.g(extraNames, "extraNames");
        String strBuildExpectedClass = buildExpectedClass(cppName, javaName, inheritedType, expectedName, storageType, str == null ? "AMSCore::Error" : str, str2 == null ? "Error" : str2);
        q qVar = new q(2);
        qVar.a(templateKey("AMSCore::Expected", cppName));
        qVar.b(extraNames);
        ArrayList arrayList = (ArrayList) qVar.f59666a;
        collectInfoMaps.Info((String[]) arrayList.toArray(new String[arrayList.size()])).pointerTypes(expectedName).define(false).javaText(strBuildExpectedClass);
    }

    public static /* synthetic */ void makeExpectedInfo$default(CollectInfoMaps collectInfoMaps, String str, String str2, String str3, String str4, String str5, StorageType storageType, String str6, String str7, String[] strArr, int i10, Object obj) {
        String lastNamespace = (i10 & 2) != 0 ? getLastNamespace(str) : str2;
        String str8 = (i10 & 4) != 0 ? lastNamespace : str3;
        makeExpectedInfo(collectInfoMaps, str, lastNamespace, str8, (i10 & 8) != 0 ? str8 : str4, (i10 & 16) != 0 ? b.e("Expected", str8) : str5, (i10 & 32) != 0 ? StorageType.Value.INSTANCE : storageType, (i10 & 64) != 0 ? null : str6, (i10 & 128) == 0 ? str7 : null, (i10 & 256) != 0 ? new String[0] : strArr);
    }

    public static final Info makeGuaranteedTaskInfo(CollectInfoMaps collectInfoMaps, String cppName, String javaName, String baseName, String inheritedType, StorageType storageType, String taskName, boolean z10) {
        l.g(collectInfoMaps, "<this>");
        l.g(cppName, "cppName");
        l.g(javaName, "javaName");
        l.g(baseName, "baseName");
        l.g(inheritedType, "inheritedType");
        l.g(storageType, "storageType");
        l.g(taskName, "taskName");
        String strBuildTaskBase = buildTaskBase(taskName, cppName, inheritedType, storageType, javaName, cppName.equals("void") ? "void" : javaName, z10, ErrorType.GuaranteedTask.INSTANCE);
        String[] strArr = cppName.equals("void") ? new String[]{"AMSCore::GuaranteedTask<>"} : new String[0];
        q qVar = new q(3);
        qVar.a(templateKey("AMSCore::Task", cppName.concat(", void")));
        qVar.a(templateKey("AMSCore::GuaranteedTask", cppName));
        qVar.b(strArr);
        ArrayList arrayList = (ArrayList) qVar.f59666a;
        Info infoJavaText = collectInfoMaps.Info((String[]) arrayList.toArray(new String[arrayList.size()])).pointerTypes(taskName).define(false).javaText(strBuildTaskBase);
        l.f(infoJavaText, "javaText(...)");
        return infoJavaText;
    }

    public static /* synthetic */ Info makeGuaranteedTaskInfo$default(CollectInfoMaps collectInfoMaps, String str, String str2, String str3, String str4, StorageType storageType, String str5, boolean z10, int i10, Object obj) {
        String lastNamespace = (i10 & 2) != 0 ? getLastNamespace(str) : str2;
        String str6 = (i10 & 4) != 0 ? lastNamespace : str3;
        return makeGuaranteedTaskInfo(collectInfoMaps, str, lastNamespace, str6, (i10 & 8) != 0 ? str6 : str4, (i10 & 16) != 0 ? StorageType.Value.INSTANCE : storageType, (i10 & 32) != 0 ? c.d(str6, "GuaranteedTask") : str5, (i10 & 64) != 0 ? false : z10);
    }

    public static final Info makeTaskAndExpectedInfo(CollectInfoMaps collectInfoMaps, String cppName, String javaName, String baseName, String inheritedType, StorageType storageType, String expectedName, String taskName, boolean z10, String str, String str2, String[] strArr) {
        String[] extraNames = strArr;
        l.g(collectInfoMaps, "<this>");
        l.g(cppName, "cppName");
        l.g(javaName, "javaName");
        l.g(baseName, "baseName");
        l.g(inheritedType, "inheritedType");
        l.g(storageType, "storageType");
        l.g(expectedName, "expectedName");
        l.g(taskName, "taskName");
        l.g(extraNames, "extraNames");
        makeExpectedInfo$default(collectInfoMaps, cppName, javaName, baseName, inheritedType, expectedName, storageType, str, str2, null, 256, null);
        String strBuildTaskBase = buildTaskBase(taskName, cppName, inheritedType, storageType, J.c('>', "NativeExpected<", inheritedType), expectedName, z10, str == null ? ErrorType.DefaultError.INSTANCE : new ErrorType.CustomErrorType(str));
        if (cppName.equals("void")) {
            q qVar = new q(2);
            qVar.a("AMSCore::Task<>");
            qVar.b(extraNames);
            ArrayList arrayList = (ArrayList) qVar.f59666a;
            extraNames = (String[]) arrayList.toArray(new String[arrayList.size()]);
        }
        q qVar2 = new q(2);
        qVar2.a(templateKey("AMSCore::Task", cppName));
        qVar2.b(extraNames);
        ArrayList arrayList2 = (ArrayList) qVar2.f59666a;
        Info infoJavaText = collectInfoMaps.Info((String[]) arrayList2.toArray(new String[arrayList2.size()])).pointerTypes(taskName).define(false).javaText(strBuildTaskBase);
        l.f(infoJavaText, "javaText(...)");
        return infoJavaText;
    }

    public static /* synthetic */ Info makeTaskAndExpectedInfo$default(CollectInfoMaps collectInfoMaps, String str, String str2, String str3, String str4, StorageType storageType, String str5, String str6, boolean z10, String str7, String str8, String[] strArr, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = getLastNamespace(str);
        }
        String str9 = str2;
        String str10 = (i10 & 4) != 0 ? str9 : str3;
        return makeTaskAndExpectedInfo(collectInfoMaps, str, str9, str10, (i10 & 8) != 0 ? str10 : str4, (i10 & 16) != 0 ? StorageType.Value.INSTANCE : storageType, (i10 & 32) != 0 ? b.e("Expected", str10) : str5, (i10 & 64) != 0 ? c.d(str10, "Task") : str6, (i10 & 128) != 0 ? false : z10, (i10 & 256) != 0 ? null : str7, (i10 & 512) != 0 ? null : str8, (i10 & 1024) != 0 ? new String[0] : strArr);
    }

    private static final String templateKey(String str, String str2) {
        StringBuilder sb2;
        if (w.x(str2, ">", false)) {
            sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append('<');
            sb2.append(str2);
            sb2.append(" >");
        } else {
            sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append('<');
            sb2.append(str2);
            sb2.append('>');
        }
        return sb2.toString();
    }
}
