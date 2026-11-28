package com.apple.mediaservices.amskit.bindings;

import ai.C8537n;
import bi.C10083v;
import bi.C10085x;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.tools.Info;
import p000A.C0001b;
import p000A.C0002c;
import p006A6.C0087m;
import p118F9.C1364j;
import p128Fj.C1471t;
import p133G3.C1491f;
import p134G4.C1505A;
import p149Gj.C1723n;
import p149Gj.C1728s;
import p149Gj.C1732w;
import p149Gj.C1735z;
import p150H.C1787a;
import p195J3.C2462J;
import p212K.C3065y0;
import p688i6.C19112q;
import p902ui.C23539j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000D\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0002\u001aq\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\u00012\b\b\u0002\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\u0002\u0010\u0011\u001a\u0085\u0001\u0010\u0012\u001a\u00020\u0013*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\u00012\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\u0002\u0010\u0017\u001aN\u0010\u0018\u001a\u00020\u0013*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\u00012\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u001a\u0010\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0002\u001aD\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\u00012\b\b\u0002\u0010\u001c\u001a\u00020\u0001H\u0002\u001aJ\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020 H\u0002\u001a0\u0010!\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u0016H\u0002\u001a\u0014\u0010#\u001a\u00020\u0001*\u00020\u00012\u0006\u0010$\u001a\u00020%H\u0002¨\u0006&"}, m26487d2 = {"templateKey", "", "outer", "cppName", "makeExpectedInfo", "", "Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;", "javaName", "baseName", "inheritedType", "expectedName", "storageType", "Lcom/apple/mediaservices/amskit/bindings/StorageType;", "customCppErrorType", "customJavaErrorType", "extraNames", "", "(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V", "makeTaskAndExpectedInfo", "Lorg/bytedeco/javacpp/tools/Info;", "taskName", "allowCompletable", "", "(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;", "makeGuaranteedTaskInfo", "getLastNamespace", "buildExpectedClass", "errorType", "javaErrorType", "buildTaskBase", "returnType", "externReturnType", "Lcom/apple/mediaservices/amskit/bindings/ErrorType;", "generateCompletableSection", "isGuaranteedSharedPtr", "fixSubsequentIndent", "i", "", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class GenerateTasksKt {
    private static final String buildExpectedClass(String str, String str2, String str3, String str4, StorageType storageType, String str5, String str6) {
        String str7;
        String strM2962l;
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
        if (C19981l.m26521c(str, "void")) {
            strM2962l = C1728s.m2962l("\n            private native void allocate();\n            public " + str4 + "() { allocate(); }\n            public " + str4 + "(Unit unit) { allocate(); }\n            ");
        } else {
            StringBuilder sbM226b = C0087m.m226b("\n            @Name(\"AMSCore::createSharedExpected<", str, ", ", str5, ">\")\n            @SharedPtr\n            private native void allocate(@ByRef(true) ");
            sbM226b.append(annotation);
            sbM226b.append(' ');
            sbM226b.append(str7);
            sbM226b.append(" value);\n\n\n            public ");
            sbM226b.append(str4);
            sbM226b.append('(');
            sbM226b.append(str2);
            sbM226b.append(" value) {\n                allocate(value);\n            }\n            ");
            strM2962l = C1728s.m2962l(sbM226b.toString());
        }
        if (storageType.getIsPointer()) {
            StringBuilder sbM2562c = C1491f.m2562c(strM2962l);
            sbM2562c.append(C1728s.m2962l("\n\n            private native void allocate();\n            public " + str4 + "() { allocate(); }\n        "));
            strM2962l = sbM2562c.toString();
        }
        StringBuilder sb2 = new StringBuilder("\n        ");
        C1505A.m2596c(sb2, C19981l.m26521c(str, "void") ? "import kotlin.Unit;" : "", "\n\n        @Name(\"AMSCore::Expected<", str, ", ");
        C1505A.m2596c(sb2, str5, ">\")\n        @NoOffset\n        @Properties(inherit = com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class)\n        public class ", str4, " extends NativeExpected<");
        sb2.append(str3);
        sb2.append("> {\n            ");
        C1505A.m2596c(sb2, fixSubsequentIndent(strM2962l, 3), "\n\n            @Name(\"AMSCore::createSharedExpectedError<", str, ", ");
        C1505A.m2596c(sb2, str5, ">\")\n            @SharedPtr\n            private native void allocate(@ByRef(true) Error error);\n\n            public ", str4, "(Error error) {\n                allocate(error);\n            }\n\n            @Override\n            @Name(\"has_value\")\n            public native boolean hasValue();\n\n            @Override\n            protected ");
        C1505A.m2596c(sb2, str2, " value() {\n                return takeValue(this);\n            }\n\n            @Namespace(\"\")\n            @Name(\"AMSCore::moveValue<", str, ", ");
        C1505A.m2596c(sb2, str5, ">\")\n            ", annotation, "\n            static protected native\n            @ByVal()\n            ");
        C1505A.m2596c(sb2, str7, " takeValue(@ByRef(true) ", str4, " expected);\n\n            @Override\n            protected native @ByVal ");
        sb2.append(str6);
        sb2.append(" error();\n        }\n    ");
        return C1728s.m2962l(sb2.toString());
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
        String strM3878c;
        boolean z11 = errorType instanceof ErrorType.GuaranteedTask;
        boolean z12 = false;
        boolean z13 = z11 && (storageType instanceof StorageType.SharedPointer);
        if (z11 && C19981l.m26521c(str2, "void")) {
            z12 = true;
        }
        String str6 = z13 ? "@SharedPtr" : "@ByVal";
        String strM3878c2 = z11 ? C2462J.m3878c('>', "GuaranteedTask<", str3) : C2462J.m3878c('>', "Task<", str3);
        if (errorType instanceof ErrorType.CustomErrorType) {
            strM3878c = C1787a.m3020f(C1787a.m3022h("AMSCore::Task<", str2, ", "), errorType.getErrorString(), '>');
        } else if (C19981l.m26521c(errorType, ErrorType.DefaultError.INSTANCE)) {
            strM3878c = C1364j.m2297c("AMSCore::Task<", str2, ", AMSCore::Error>");
        } else {
            if (!C19981l.m26521c(errorType, ErrorType.GuaranteedTask.INSTANCE)) {
                throw new C8537n();
            }
            strM3878c = C2462J.m3878c('>', "AMSCore::GuaranteedTask<", str2);
        }
        StringBuilder sbM226b = C0087m.m226b("\n    import kotlin.coroutines.Continuation;\n    import kotlin.Unit;\n    import android.util.Log;\n\n    @Name(\"", strM3878c, "\")\n    @Properties(inherit = com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class)\n    @Platform(include = {\n        \"AMSKit/Android/library/src/main/cpp/TaskAdaptor.hpp\",\n        \"AMSKit/Android/library/src/main/cpp/CompletableTaskAdaptor.hpp\"})\n    public class ", str, " extends ");
        C1505A.m2596c(sbM226b, strM3878c2, " {\n        @Name(\"::AMSCore::TaskCallbackAdaptor<", str2, ", ");
        C1505A.m2596c(sbM226b, errorType.getErrorString(), ">\")\n        static class TaskCallbackAdaptor extends Pointer {\n            @SharedPtr\n            static native TaskCallbackAdaptor make();\n\n            native void then(\n                @Raw NativeCallback callback,\n                @Raw(withEnv = true) Class<NativeCallback> clazz,\n                @ByRef(true) ", str, " task);\n\n            ");
        C1505A.m2596c(sbM226b, str6, " native ", str5, " get();\n        }\n\n        @Override\n        protected void fromContinuation(Continuation<? super ");
        C1505A.m2596c(sbM226b, str4, "> continuation) {\n            TaskCallbackAdaptor taskCallbackAdaptor = TaskCallbackAdaptor.make();\n            ", str, " self = this;\n            NativeCallback nativeCallback = new NativeCallback() {\n                @Override\n                public void call() {\n                    try {\n                        ");
        sbM226b.append(z12 ? "taskCallbackAdaptor.get(); continuation.resumeWith(Unit.INSTANCE);" : "continuation.resumeWith(taskCallbackAdaptor.get());");
        sbM226b.append("\n                    } finally {\n                        taskCallbackAdaptor.close();\n                        self.close();\n                    }\n                }\n            };\n\n            taskCallbackAdaptor.then(nativeCallback, NativeCallback.class, this);\n        }\n\n        ");
        sbM226b.append(z10 ? fixSubsequentIndent(generateCompletableSection(str2, str5, str, errorType, z13), 2) : "");
        sbM226b.append("\n    }\n    ");
        return C1728s.m2962l(sbM226b.toString());
    }

    public static /* synthetic */ String buildTaskBase$default(String str, String str2, String str3, StorageType storageType, String str4, String str5, boolean z10, ErrorType errorType, int i10, Object obj) {
        if ((i10 & 64) != 0) {
            z10 = false;
        }
        return buildTaskBase(str, str2, str3, storageType, str4, str5, z10, errorType);
    }

    private static final String fixSubsequentIndent(String str, int i10) {
        String strM14454j0 = C10083v.m14454j0(C23539j.m29866n(0, i10), "", "\n", null, new C3065y0(5), 28);
        C19981l.m26525g(str, "<this>");
        return C1471t.m2514F(new C1735z(str), strM14454j0, null, 62);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence fixSubsequentIndent$lambda$1(int i10) {
        return "    ";
    }

    private static final String generateCompletableSection(String str, String str2, String str3, ErrorType errorType, boolean z10) {
        String strM2297c;
        if (C19981l.m26521c(str2, "void")) {
            strM2297c = "";
        } else {
            strM2297c = z10 ? C1364j.m2297c("@SharedPtr ", str2, " value") : C1364j.m2297c("@ByRef(true) ", str2, " value ");
        }
        StringBuilder sbM3022h = C1787a.m3022h("\n    @Namespace(\"\")\n    @Name(\"::AMSCore::CompletableTaskAdaptor<", str, ", ");
        C1505A.m2596c(sbM3022h, errorType.getErrorString(), ">\")\n    public static class Completable extends Pointer implements ICompletable {\n        @SharedPtr\n        public static native Completable make();\n\n        public native void complete(", strM2297c, ");\n\n        ");
        sbM3022h.append(errorType instanceof ErrorType.GuaranteedTask ? "" : C1364j.m2297c("\n        @Override\n        public void completeError(Error error) {\n            complete(new ", str2, "(error));\n        }\n        "));
        sbM3022h.append("\n\n        @ByVal\n        public native ");
        sbM3022h.append(str3);
        sbM3022h.append(" takeTask();\n    }\n    ");
        return C1728s.m2962l(sbM3022h.toString());
    }

    private static final String getLastNamespace(String str) {
        Collection collectionM14420G0;
        List listM2941h = new C1723n("::").m2941h(0, str);
        if (listM2941h.isEmpty()) {
            collectionM14420G0 = C10085x.f36819a;
        } else {
            ListIterator listIterator = listM2941h.listIterator(listM2941h.size());
            while (listIterator.hasPrevious()) {
                if (((String) listIterator.previous()).length() != 0) {
                    collectionM14420G0 = C10083v.m14420G0(listM2941h, listIterator.nextIndex() + 1);
                }
            }
            collectionM14420G0 = C10085x.f36819a;
        }
        String[] strArr = (String[]) collectionM14420G0.toArray(new String[0]);
        return strArr[strArr.length - 1];
    }

    public static final void makeExpectedInfo(CollectInfoMaps collectInfoMaps, String cppName, String javaName, String baseName, String inheritedType, String expectedName, StorageType storageType, String str, String str2, String[] extraNames) {
        C19981l.m26525g(collectInfoMaps, "<this>");
        C19981l.m26525g(cppName, "cppName");
        C19981l.m26525g(javaName, "javaName");
        C19981l.m26525g(baseName, "baseName");
        C19981l.m26525g(inheritedType, "inheritedType");
        C19981l.m26525g(expectedName, "expectedName");
        C19981l.m26525g(storageType, "storageType");
        C19981l.m26525g(extraNames, "extraNames");
        String strBuildExpectedClass = buildExpectedClass(cppName, javaName, inheritedType, expectedName, storageType, str == null ? "AMSCore::Error" : str, str2 == null ? "Error" : str2);
        C19112q c19112q = new C19112q(2);
        c19112q.m25320a(templateKey("AMSCore::Expected", cppName));
        c19112q.m25321b(extraNames);
        ArrayList arrayList = (ArrayList) c19112q.f61234a;
        collectInfoMaps.Info((String[]) arrayList.toArray(new String[arrayList.size()])).pointerTypes(expectedName).define(false).javaText(strBuildExpectedClass);
    }

    public static /* synthetic */ void makeExpectedInfo$default(CollectInfoMaps collectInfoMaps, String str, String str2, String str3, String str4, String str5, StorageType storageType, String str6, String str7, String[] strArr, int i10, Object obj) {
        String lastNamespace = (i10 & 2) != 0 ? getLastNamespace(str) : str2;
        String str8 = (i10 & 4) != 0 ? lastNamespace : str3;
        makeExpectedInfo(collectInfoMaps, str, lastNamespace, str8, (i10 & 8) != 0 ? str8 : str4, (i10 & 16) != 0 ? C0001b.m5e("Expected", str8) : str5, (i10 & 32) != 0 ? StorageType.Value.INSTANCE : storageType, (i10 & 64) != 0 ? null : str6, (i10 & 128) == 0 ? str7 : null, (i10 & 256) != 0 ? new String[0] : strArr);
    }

    public static final Info makeGuaranteedTaskInfo(CollectInfoMaps collectInfoMaps, String cppName, String javaName, String baseName, String inheritedType, StorageType storageType, String taskName, boolean z10) {
        C19981l.m26525g(collectInfoMaps, "<this>");
        C19981l.m26525g(cppName, "cppName");
        C19981l.m26525g(javaName, "javaName");
        C19981l.m26525g(baseName, "baseName");
        C19981l.m26525g(inheritedType, "inheritedType");
        C19981l.m26525g(storageType, "storageType");
        C19981l.m26525g(taskName, "taskName");
        String strBuildTaskBase = buildTaskBase(taskName, cppName, inheritedType, storageType, javaName, cppName.equals("void") ? "void" : javaName, z10, ErrorType.GuaranteedTask.INSTANCE);
        String[] strArr = cppName.equals("void") ? new String[]{"AMSCore::GuaranteedTask<>"} : new String[0];
        C19112q c19112q = new C19112q(3);
        c19112q.m25320a(templateKey("AMSCore::Task", cppName.concat(", void")));
        c19112q.m25320a(templateKey("AMSCore::GuaranteedTask", cppName));
        c19112q.m25321b(strArr);
        ArrayList arrayList = (ArrayList) c19112q.f61234a;
        Info infoJavaText = collectInfoMaps.Info((String[]) arrayList.toArray(new String[arrayList.size()])).pointerTypes(taskName).define(false).javaText(strBuildTaskBase);
        C19981l.m26524f(infoJavaText, "javaText(...)");
        return infoJavaText;
    }

    public static /* synthetic */ Info makeGuaranteedTaskInfo$default(CollectInfoMaps collectInfoMaps, String str, String str2, String str3, String str4, StorageType storageType, String str5, boolean z10, int i10, Object obj) {
        String lastNamespace = (i10 & 2) != 0 ? getLastNamespace(str) : str2;
        String str6 = (i10 & 4) != 0 ? lastNamespace : str3;
        return makeGuaranteedTaskInfo(collectInfoMaps, str, lastNamespace, str6, (i10 & 8) != 0 ? str6 : str4, (i10 & 16) != 0 ? StorageType.Value.INSTANCE : storageType, (i10 & 32) != 0 ? C0002c.m10d(str6, "GuaranteedTask") : str5, (i10 & 64) != 0 ? false : z10);
    }

    public static final Info makeTaskAndExpectedInfo(CollectInfoMaps collectInfoMaps, String cppName, String javaName, String baseName, String inheritedType, StorageType storageType, String expectedName, String taskName, boolean z10, String str, String str2, String[] strArr) {
        String[] extraNames = strArr;
        C19981l.m26525g(collectInfoMaps, "<this>");
        C19981l.m26525g(cppName, "cppName");
        C19981l.m26525g(javaName, "javaName");
        C19981l.m26525g(baseName, "baseName");
        C19981l.m26525g(inheritedType, "inheritedType");
        C19981l.m26525g(storageType, "storageType");
        C19981l.m26525g(expectedName, "expectedName");
        C19981l.m26525g(taskName, "taskName");
        C19981l.m26525g(extraNames, "extraNames");
        makeExpectedInfo$default(collectInfoMaps, cppName, javaName, baseName, inheritedType, expectedName, storageType, str, str2, null, 256, null);
        String strBuildTaskBase = buildTaskBase(taskName, cppName, inheritedType, storageType, C2462J.m3878c('>', "NativeExpected<", inheritedType), expectedName, z10, str == null ? ErrorType.DefaultError.INSTANCE : new ErrorType.CustomErrorType(str));
        if (cppName.equals("void")) {
            C19112q c19112q = new C19112q(2);
            c19112q.m25320a("AMSCore::Task<>");
            c19112q.m25321b(extraNames);
            ArrayList arrayList = (ArrayList) c19112q.f61234a;
            extraNames = (String[]) arrayList.toArray(new String[arrayList.size()]);
        }
        C19112q c19112q2 = new C19112q(2);
        c19112q2.m25320a(templateKey("AMSCore::Task", cppName));
        c19112q2.m25321b(extraNames);
        ArrayList arrayList2 = (ArrayList) c19112q2.f61234a;
        Info infoJavaText = collectInfoMaps.Info((String[]) arrayList2.toArray(new String[arrayList2.size()])).pointerTypes(taskName).define(false).javaText(strBuildTaskBase);
        C19981l.m26524f(infoJavaText, "javaText(...)");
        return infoJavaText;
    }

    public static /* synthetic */ Info makeTaskAndExpectedInfo$default(CollectInfoMaps collectInfoMaps, String str, String str2, String str3, String str4, StorageType storageType, String str5, String str6, boolean z10, String str7, String str8, String[] strArr, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = getLastNamespace(str);
        }
        String str9 = str2;
        String str10 = (i10 & 4) != 0 ? str9 : str3;
        return makeTaskAndExpectedInfo(collectInfoMaps, str, str9, str10, (i10 & 8) != 0 ? str10 : str4, (i10 & 16) != 0 ? StorageType.Value.INSTANCE : storageType, (i10 & 32) != 0 ? C0001b.m5e("Expected", str10) : str5, (i10 & 64) != 0 ? C0002c.m10d(str10, "Task") : str6, (i10 & 128) != 0 ? false : z10, (i10 & 256) != 0 ? null : str7, (i10 & 512) != 0 ? null : str8, (i10 & 1024) != 0 ? new String[0] : strArr);
    }

    private static final String templateKey(String str, String str2) {
        StringBuilder sb2;
        if (C1732w.m2979x(str2, ">", false)) {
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
