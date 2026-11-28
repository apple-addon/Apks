package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0002\u001aq\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\u00012\b\b\u0002\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\u0002\u0010\u0011\u001a\u0085\u0001\u0010\u0012\u001a\u00020\u0013*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\u00012\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\u0002\u0010\u0017\u001aN\u0010\u0018\u001a\u00020\u0013*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\u00012\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u001a\u0010\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0002\u001aD\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\u00012\b\b\u0002\u0010\u001c\u001a\u00020\u0001H\u0002\u001aJ\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020 H\u0002\u001a0\u0010!\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u0016H\u0002\u001a\u0014\u0010#\u001a\u00020\u0001*\u00020\u00012\u0006\u0010$\u001a\u00020%H\u0002¨\u0006&"}, d2 = {"templateKey", "", "outer", "cppName", "makeExpectedInfo", "", "Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;", "javaName", "baseName", "inheritedType", "expectedName", "storageType", "Lcom/apple/mediaservices/amskit/bindings/StorageType;", "customCppErrorType", "customJavaErrorType", "extraNames", "", "(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V", "makeTaskAndExpectedInfo", "Lorg/bytedeco/javacpp/tools/Info;", "taskName", "allowCompletable", "", "(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;", "makeGuaranteedTaskInfo", "getLastNamespace", "buildExpectedClass", "errorType", "javaErrorType", "buildTaskBase", "returnType", "externReturnType", "Lcom/apple/mediaservices/amskit/bindings/ErrorType;", "generateCompletableSection", "isGuaranteedSharedPtr", "fixSubsequentIndent", "i", "", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class GenerateTasksKt {
    public static /* synthetic */ java.lang.CharSequence a(int r0) {
            java.lang.CharSequence r0 = fixSubsequentIndent$lambda$1(r0)
            return r0
    }

    private static final java.lang.String buildExpectedClass(java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, com.apple.mediaservices.amskit.bindings.StorageType r10, java.lang.String r11, java.lang.String r12) {
            int r0 = r7.hashCode()
            switch(r0) {
                case -1808118735: goto L44;
                case -672261858: goto L38;
                case 2086184: goto L2c;
                case 2374300: goto L20;
                case 1729365000: goto L14;
                case 2052876273: goto L8;
                default: goto L7;
            }
        L7:
            goto L4c
        L8:
            java.lang.String r0 = "Double"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L11
            goto L4c
        L11:
            java.lang.String r0 = "double"
            goto L50
        L14:
            java.lang.String r0 = "Boolean"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L1d
            goto L4c
        L1d:
            java.lang.String r0 = "boolean"
            goto L50
        L20:
            java.lang.String r0 = "Long"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L29
            goto L4c
        L29:
            java.lang.String r0 = "long"
            goto L50
        L2c:
            java.lang.String r0 = "Byte"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L35
            goto L4c
        L35:
            java.lang.String r0 = "byte"
            goto L50
        L38:
            java.lang.String r0 = "Integer"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L41
            goto L4c
        L41:
            java.lang.String r0 = "int"
            goto L50
        L44:
            java.lang.String r0 = "String"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L4e
        L4c:
            r0 = r7
            goto L50
        L4e:
            java.lang.String r0 = "@StdString String"
        L50:
            java.lang.String r1 = r10.getAnnotation()
            java.lang.String r2 = "void"
            boolean r3 = kotlin.jvm.internal.l.c(r6, r2)
            java.lang.String r4 = ", "
            if (r3 == 0) goto L7e
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "\n            private native void allocate();\n            public "
            r3.<init>(r5)
            r3.append(r9)
            java.lang.String r5 = "() { allocate(); }\n            public "
            r3.append(r5)
            r3.append(r9)
            java.lang.String r5 = "(Unit unit) { allocate(); }\n            "
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            java.lang.String r3 = Gj.s.l(r3)
            goto Lae
        L7e:
            java.lang.String r3 = "\n            @Name(\"AMSCore::createSharedExpected<"
            java.lang.String r5 = ">\")\n            @SharedPtr\n            private native void allocate(@ByRef(true) "
            java.lang.StringBuilder r3 = A6.m.b(r3, r6, r4, r11, r5)
            r3.append(r1)
            r5 = 32
            r3.append(r5)
            r3.append(r0)
            java.lang.String r5 = " value);\n\n\n            public "
            r3.append(r5)
            r3.append(r9)
            r5 = 40
            r3.append(r5)
            r3.append(r7)
            java.lang.String r5 = " value) {\n                allocate(value);\n            }\n            "
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            java.lang.String r3 = Gj.s.l(r3)
        Lae:
            boolean r10 = r10.isPointer()
            if (r10 == 0) goto Ld6
            java.lang.StringBuilder r10 = G3.f.c(r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "\n\n            private native void allocate();\n            public "
            r3.<init>(r5)
            r3.append(r9)
            java.lang.String r5 = "() { allocate(); }\n        "
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            java.lang.String r3 = Gj.s.l(r3)
            r10.append(r3)
            java.lang.String r3 = r10.toString()
        Ld6:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r5 = "\n        "
            r10.<init>(r5)
            boolean r2 = kotlin.jvm.internal.l.c(r6, r2)
            if (r2 == 0) goto Le6
            java.lang.String r2 = "import kotlin.Unit;"
            goto Le8
        Le6:
            java.lang.String r2 = ""
        Le8:
            java.lang.String r5 = "\n\n        @Name(\"AMSCore::Expected<"
            G4.A.c(r10, r2, r5, r6, r4)
            java.lang.String r2 = ">\")\n        @NoOffset\n        @Properties(inherit = com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class)\n        public class "
            java.lang.String r5 = " extends NativeExpected<"
            G4.A.c(r10, r11, r2, r9, r5)
            r10.append(r8)
            java.lang.String r8 = "> {\n            "
            r10.append(r8)
            r8 = 3
            java.lang.String r8 = fixSubsequentIndent(r3, r8)
            java.lang.String r2 = "\n\n            @Name(\"AMSCore::createSharedExpectedError<"
            G4.A.c(r10, r8, r2, r6, r4)
            java.lang.String r8 = ">\")\n            @SharedPtr\n            private native void allocate(@ByRef(true) Error error);\n\n            public "
            java.lang.String r2 = "(Error error) {\n                allocate(error);\n            }\n\n            @Override\n            @Name(\"has_value\")\n            public native boolean hasValue();\n\n            @Override\n            protected "
            G4.A.c(r10, r11, r8, r9, r2)
            java.lang.String r8 = " value() {\n                return takeValue(this);\n            }\n\n            @Namespace(\"\")\n            @Name(\"AMSCore::moveValue<"
            G4.A.c(r10, r7, r8, r6, r4)
            java.lang.String r6 = ">\")\n            "
            java.lang.String r7 = "\n            static protected native\n            @ByVal()\n            "
            G4.A.c(r10, r11, r6, r1, r7)
            java.lang.String r6 = " takeValue(@ByRef(true) "
            java.lang.String r7 = " expected);\n\n            @Override\n            protected native @ByVal "
            G4.A.c(r10, r0, r6, r9, r7)
            r10.append(r12)
            java.lang.String r6 = " error();\n        }\n    "
            r10.append(r6)
            java.lang.String r6 = r10.toString()
            java.lang.String r6 = Gj.s.l(r6)
            return r6
    }

    public static /* synthetic */ java.lang.String buildExpectedClass$default(java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, com.apple.mediaservices.amskit.bindings.StorageType r11, java.lang.String r12, java.lang.String r13, int r14, java.lang.Object r15) {
            r15 = r14 & 32
            if (r15 == 0) goto L6
            java.lang.String r12 = "AMSCore::Error"
        L6:
            r5 = r12
            r12 = r14 & 64
            if (r12 == 0) goto Ld
            java.lang.String r13 = "Error"
        Ld:
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r6 = r13
            java.lang.String r7 = buildExpectedClass(r0, r1, r2, r3, r4, r5, r6)
            return r7
    }

    private static final java.lang.String buildTaskBase(java.lang.String r8, java.lang.String r9, java.lang.String r10, com.apple.mediaservices.amskit.bindings.StorageType r11, java.lang.String r12, java.lang.String r13, boolean r14, com.apple.mediaservices.amskit.bindings.ErrorType r15) {
            boolean r0 = r15 instanceof com.apple.mediaservices.amskit.bindings.ErrorType.GuaranteedTask
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Lc
            boolean r11 = r11 instanceof com.apple.mediaservices.amskit.bindings.StorageType.SharedPointer
            if (r11 == 0) goto Lc
            r11 = r2
            goto Ld
        Lc:
            r11 = r1
        Ld:
            if (r0 == 0) goto L18
            java.lang.String r3 = "void"
            boolean r3 = kotlin.jvm.internal.l.c(r9, r3)
            if (r3 == 0) goto L18
            r1 = r2
        L18:
            if (r11 == 0) goto L1d
            java.lang.String r3 = "@SharedPtr"
            goto L1f
        L1d:
            java.lang.String r3 = "@ByVal"
        L1f:
            r4 = 62
            if (r0 == 0) goto L2a
            java.lang.String r0 = "GuaranteedTask<"
            java.lang.String r10 = J3.J.c(r4, r0, r10)
            goto L30
        L2a:
            java.lang.String r0 = "Task<"
            java.lang.String r10 = J3.J.c(r4, r0, r10)
        L30:
            boolean r0 = r15 instanceof com.apple.mediaservices.amskit.bindings.ErrorType.CustomErrorType
            java.lang.String r5 = ", "
            java.lang.String r6 = "AMSCore::Task<"
            if (r0 == 0) goto L45
            java.lang.StringBuilder r0 = H.C1151a.h(r6, r9, r5)
            java.lang.String r6 = r15.getErrorString()
            java.lang.String r0 = H.C1151a.f(r0, r6, r4)
            goto L62
        L45:
            com.apple.mediaservices.amskit.bindings.ErrorType$DefaultError r0 = com.apple.mediaservices.amskit.bindings.ErrorType.DefaultError.INSTANCE
            boolean r0 = kotlin.jvm.internal.l.c(r15, r0)
            if (r0 == 0) goto L54
            java.lang.String r0 = ", AMSCore::Error>"
            java.lang.String r0 = F9.j.c(r6, r9, r0)
            goto L62
        L54:
            com.apple.mediaservices.amskit.bindings.ErrorType$GuaranteedTask r0 = com.apple.mediaservices.amskit.bindings.ErrorType.GuaranteedTask.INSTANCE
            boolean r0 = kotlin.jvm.internal.l.c(r15, r0)
            if (r0 == 0) goto Lb8
            java.lang.String r0 = "AMSCore::GuaranteedTask<"
            java.lang.String r0 = J3.J.c(r4, r0, r9)
        L62:
            java.lang.String r4 = "\n    import kotlin.coroutines.Continuation;\n    import kotlin.Unit;\n    import android.util.Log;\n\n    @Name(\""
            java.lang.String r6 = "\")\n    @Properties(inherit = com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class)\n    @Platform(include = {\n        \"AMSKit/Android/library/src/main/cpp/TaskAdaptor.hpp\",\n        \"AMSKit/Android/library/src/main/cpp/CompletableTaskAdaptor.hpp\"})\n    public class "
            java.lang.String r7 = " extends "
            java.lang.StringBuilder r0 = A6.m.b(r4, r0, r6, r8, r7)
            java.lang.String r4 = " {\n        @Name(\"::AMSCore::TaskCallbackAdaptor<"
            G4.A.c(r0, r10, r4, r9, r5)
            java.lang.String r10 = r15.getErrorString()
            java.lang.String r4 = ">\")\n        static class TaskCallbackAdaptor extends Pointer {\n            @SharedPtr\n            static native TaskCallbackAdaptor make();\n\n            native void then(\n                @Raw NativeCallback callback,\n                @Raw(withEnv = true) Class<NativeCallback> clazz,\n                @ByRef(true) "
            java.lang.String r5 = " task);\n\n            "
            G4.A.c(r0, r10, r4, r8, r5)
            java.lang.String r10 = " native "
            java.lang.String r4 = " get();\n        }\n\n        @Override\n        protected void fromContinuation(Continuation<? super "
            G4.A.c(r0, r3, r10, r13, r4)
            java.lang.String r10 = "> continuation) {\n            TaskCallbackAdaptor taskCallbackAdaptor = TaskCallbackAdaptor.make();\n            "
            java.lang.String r3 = " self = this;\n            NativeCallback nativeCallback = new NativeCallback() {\n                @Override\n                public void call() {\n                    try {\n                        "
            G4.A.c(r0, r12, r10, r8, r3)
            if (r1 == 0) goto L8f
            java.lang.String r10 = "taskCallbackAdaptor.get(); continuation.resumeWith(Unit.INSTANCE);"
            goto L91
        L8f:
            java.lang.String r10 = "continuation.resumeWith(taskCallbackAdaptor.get());"
        L91:
            r0.append(r10)
            java.lang.String r10 = "\n                    } finally {\n                        taskCallbackAdaptor.close();\n                        self.close();\n                    }\n                }\n            };\n\n            taskCallbackAdaptor.then(nativeCallback, NativeCallback.class, this);\n        }\n\n        "
            r0.append(r10)
            if (r14 != r2) goto La5
            java.lang.String r8 = generateCompletableSection(r9, r13, r8, r15, r11)
            r9 = 2
            java.lang.String r8 = fixSubsequentIndent(r8, r9)
            goto La7
        La5:
            java.lang.String r8 = ""
        La7:
            r0.append(r8)
            java.lang.String r8 = "\n    }\n    "
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            java.lang.String r8 = Gj.s.l(r8)
            return r8
        Lb8:
            ai.n r8 = new ai.n
            r8.<init>()
            throw r8
    }

    public static /* synthetic */ java.lang.String buildTaskBase$default(java.lang.String r8, java.lang.String r9, java.lang.String r10, com.apple.mediaservices.amskit.bindings.StorageType r11, java.lang.String r12, java.lang.String r13, boolean r14, com.apple.mediaservices.amskit.bindings.ErrorType r15, int r16, java.lang.Object r17) {
            r0 = r16 & 64
            if (r0 == 0) goto L5
            r14 = 0
        L5:
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            java.lang.String r8 = buildTaskBase(r0, r1, r2, r3, r4, r5, r6, r7)
            return r8
    }

    private static final java.lang.String fixSubsequentIndent(java.lang.String r7, int r8) {
            r0 = 0
            ui.f r1 = p425ui.j.n(r0, r8)
            K.y0 r5 = new K.y0
            r8 = 5
            r5.<init>(r8)
            java.lang.String r3 = "\n"
            r4 = 0
            java.lang.String r2 = ""
            r6 = 28
            java.lang.String r8 = p042bi.v.j0(r1, r2, r3, r4, r5, r6)
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r7, r0)
            Gj.z r0 = new Gj.z
            r0.<init>(r7)
            r7 = 62
            r1 = 0
            java.lang.String r7 = Fj.t.F(r0, r8, r1, r7)
            return r7
    }

    private static final java.lang.CharSequence fixSubsequentIndent$lambda$1(int r0) {
            java.lang.String r0 = "    "
            return r0
    }

    private static final java.lang.String generateCompletableSection(java.lang.String r4, java.lang.String r5, java.lang.String r6, com.apple.mediaservices.amskit.bindings.ErrorType r7, boolean r8) {
            java.lang.String r0 = "void"
            boolean r0 = kotlin.jvm.internal.l.c(r5, r0)
            java.lang.String r1 = ""
            if (r0 == 0) goto Lc
            r8 = r1
            goto L1f
        Lc:
            if (r8 == 0) goto L17
            java.lang.String r8 = "@SharedPtr "
            java.lang.String r0 = " value"
            java.lang.String r8 = F9.j.c(r8, r5, r0)
            goto L1f
        L17:
            java.lang.String r8 = "@ByRef(true) "
            java.lang.String r0 = " value "
            java.lang.String r8 = F9.j.c(r8, r5, r0)
        L1f:
            java.lang.String r0 = "\n    @Namespace(\"\")\n    @Name(\"::AMSCore::CompletableTaskAdaptor<"
            java.lang.String r2 = ", "
            java.lang.StringBuilder r4 = H.C1151a.h(r0, r4, r2)
            java.lang.String r0 = r7.getErrorString()
            java.lang.String r2 = ">\")\n    public static class Completable extends Pointer implements ICompletable {\n        @SharedPtr\n        public static native Completable make();\n\n        public native void complete("
            java.lang.String r3 = ");\n\n        "
            G4.A.c(r4, r0, r2, r8, r3)
            boolean r7 = r7 instanceof com.apple.mediaservices.amskit.bindings.ErrorType.GuaranteedTask
            if (r7 != 0) goto L3e
            java.lang.String r7 = "\n        @Override\n        public void completeError(Error error) {\n            complete(new "
            java.lang.String r8 = "(error));\n        }\n        "
            java.lang.String r1 = F9.j.c(r7, r5, r8)
        L3e:
            r4.append(r1)
            java.lang.String r5 = "\n\n        @ByVal\n        public native "
            r4.append(r5)
            r4.append(r6)
            java.lang.String r5 = " takeTask();\n    }\n    "
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.String r4 = Gj.s.l(r4)
            return r4
    }

    private static final java.lang.String getLastNamespace(java.lang.String r3) {
            Gj.n r0 = new Gj.n
            java.lang.String r1 = "::"
            r0.<init>(r1)
            r1 = 0
            java.util.List r3 = r0.h(r1, r3)
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L38
            int r0 = r3.size()
            java.util.ListIterator r0 = r3.listIterator(r0)
        L1a:
            boolean r2 = r0.hasPrevious()
            if (r2 == 0) goto L38
            java.lang.Object r2 = r0.previous()
            java.lang.String r2 = (java.lang.String) r2
            int r2 = r2.length()
            if (r2 != 0) goto L2d
            goto L1a
        L2d:
            int r0 = r0.nextIndex()
            int r0 = r0 + 1
            java.util.List r3 = p042bi.v.G0(r3, r0)
            goto L3a
        L38:
            bi.x r3 = p042bi.x.f36258a
        L3a:
            java.lang.String[] r0 = new java.lang.String[r1]
            java.lang.Object[] r3 = r3.toArray(r0)
            java.lang.String[] r3 = (java.lang.String[]) r3
            int r0 = r3.length
            int r0 = r0 + (-1)
            r3 = r3[r0]
            return r3
    }

    public static final void makeExpectedInfo(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, com.apple.mediaservices.amskit.bindings.StorageType r14, java.lang.String r15, java.lang.String r16, java.lang.String[] r17) {
            r0 = r17
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r8, r1)
            java.lang.String r1 = "cppName"
            kotlin.jvm.internal.l.g(r9, r1)
            java.lang.String r1 = "javaName"
            kotlin.jvm.internal.l.g(r10, r1)
            java.lang.String r1 = "baseName"
            kotlin.jvm.internal.l.g(r11, r1)
            java.lang.String r11 = "inheritedType"
            kotlin.jvm.internal.l.g(r12, r11)
            java.lang.String r11 = "expectedName"
            kotlin.jvm.internal.l.g(r13, r11)
            java.lang.String r11 = "storageType"
            kotlin.jvm.internal.l.g(r14, r11)
            java.lang.String r11 = "extraNames"
            kotlin.jvm.internal.l.g(r0, r11)
            if (r15 != 0) goto L30
            java.lang.String r11 = "AMSCore::Error"
            r6 = r11
            goto L31
        L30:
            r6 = r15
        L31:
            if (r16 != 0) goto L3c
            java.lang.String r11 = "Error"
            r7 = r11
        L36:
            r1 = r9
            r2 = r10
            r3 = r12
            r4 = r13
            r5 = r14
            goto L3f
        L3c:
            r7 = r16
            goto L36
        L3f:
            java.lang.String r10 = buildExpectedClass(r1, r2, r3, r4, r5, r6, r7)
            i6.q r11 = new i6.q
            r12 = 2
            r11.<init>(r12)
            java.lang.String r12 = "AMSCore::Expected"
            java.lang.String r9 = templateKey(r12, r9)
            r11.a(r9)
            r11.b(r0)
            java.lang.Object r9 = r11.f59666a
            java.util.ArrayList r9 = (java.util.ArrayList) r9
            int r11 = r9.size()
            java.lang.String[] r11 = new java.lang.String[r11]
            java.lang.Object[] r9 = r9.toArray(r11)
            java.lang.String[] r9 = (java.lang.String[]) r9
            org.bytedeco.javacpp.tools.Info r8 = r8.Info(r9)
            java.lang.String[] r9 = new java.lang.String[]{r13}
            org.bytedeco.javacpp.tools.Info r8 = r8.pointerTypes(r9)
            r9 = 0
            org.bytedeco.javacpp.tools.Info r8 = r8.define(r9)
            r8.javaText(r10)
            return
    }

    public static /* synthetic */ void makeExpectedInfo$default(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, com.apple.mediaservices.amskit.bindings.StorageType r15, java.lang.String r16, java.lang.String r17, java.lang.String[] r18, int r19, java.lang.Object r20) {
            r0 = r19
            r1 = r0 & 2
            if (r1 == 0) goto Lb
            java.lang.String r1 = getLastNamespace(r10)
            goto Lc
        Lb:
            r1 = r11
        Lc:
            r2 = r0 & 4
            if (r2 == 0) goto L12
            r2 = r1
            goto L13
        L12:
            r2 = r12
        L13:
            r3 = r0 & 8
            if (r3 == 0) goto L19
            r3 = r2
            goto L1a
        L19:
            r3 = r13
        L1a:
            r4 = r0 & 16
            if (r4 == 0) goto L25
            java.lang.String r4 = "Expected"
            java.lang.String r4 = A.b.e(r4, r2)
            goto L26
        L25:
            r4 = r14
        L26:
            r5 = r0 & 32
            if (r5 == 0) goto L2d
            com.apple.mediaservices.amskit.bindings.StorageType$Value r5 = com.apple.mediaservices.amskit.bindings.StorageType.Value.INSTANCE
            goto L2e
        L2d:
            r5 = r15
        L2e:
            r6 = r0 & 64
            r7 = 0
            if (r6 == 0) goto L35
            r6 = r7
            goto L37
        L35:
            r6 = r16
        L37:
            r8 = r0 & 128(0x80, float:1.8E-43)
            if (r8 == 0) goto L3c
            goto L3e
        L3c:
            r7 = r17
        L3e:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L55
            r0 = 0
            java.lang.String[] r0 = new java.lang.String[r0]
            r20 = r0
        L47:
            r11 = r9
            r12 = r10
            r13 = r1
            r14 = r2
            r15 = r3
            r16 = r4
            r17 = r5
            r18 = r6
            r19 = r7
            goto L58
        L55:
            r20 = r18
            goto L47
        L58:
            makeExpectedInfo(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return
    }

    public static final org.bytedeco.javacpp.tools.Info makeGuaranteedTaskInfo(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, com.apple.mediaservices.amskit.bindings.StorageType r13, java.lang.String r14, boolean r15) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "cppName"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "javaName"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "baseName"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r11 = "inheritedType"
            kotlin.jvm.internal.l.g(r12, r11)
            java.lang.String r11 = "storageType"
            kotlin.jvm.internal.l.g(r13, r11)
            java.lang.String r11 = "taskName"
            kotlin.jvm.internal.l.g(r14, r11)
            java.lang.String r11 = "void"
            boolean r1 = r9.equals(r11)
            if (r1 == 0) goto L2d
            r5 = r11
            goto L2e
        L2d:
            r5 = r10
        L2e:
            com.apple.mediaservices.amskit.bindings.ErrorType$GuaranteedTask r7 = com.apple.mediaservices.amskit.bindings.ErrorType.GuaranteedTask.INSTANCE
            r1 = r9
            r4 = r10
            r2 = r12
            r3 = r13
            r0 = r14
            r6 = r15
            java.lang.String r10 = buildTaskBase(r0, r1, r2, r3, r4, r5, r6, r7)
            boolean r11 = r9.equals(r11)
            r12 = 0
            if (r11 == 0) goto L49
            r11 = 1
            java.lang.String[] r11 = new java.lang.String[r11]
            java.lang.String r13 = "AMSCore::GuaranteedTask<>"
            r11[r12] = r13
            goto L4b
        L49:
            java.lang.String[] r11 = new java.lang.String[r12]
        L4b:
            i6.q r13 = new i6.q
            r0 = 3
            r13.<init>(r0)
            java.lang.String r0 = ", void"
            java.lang.String r0 = r9.concat(r0)
            java.lang.String r2 = "AMSCore::Task"
            java.lang.String r0 = templateKey(r2, r0)
            r13.a(r0)
            java.lang.String r0 = "AMSCore::GuaranteedTask"
            java.lang.String r9 = templateKey(r0, r9)
            r13.a(r9)
            r13.b(r11)
            java.lang.Object r9 = r13.f59666a
            java.util.ArrayList r9 = (java.util.ArrayList) r9
            int r11 = r9.size()
            java.lang.String[] r11 = new java.lang.String[r11]
            java.lang.Object[] r9 = r9.toArray(r11)
            java.lang.String[] r9 = (java.lang.String[]) r9
            org.bytedeco.javacpp.tools.Info r8 = r8.Info(r9)
            java.lang.String[] r9 = new java.lang.String[]{r14}
            org.bytedeco.javacpp.tools.Info r8 = r8.pointerTypes(r9)
            org.bytedeco.javacpp.tools.Info r8 = r8.define(r12)
            org.bytedeco.javacpp.tools.Info r8 = r8.javaText(r10)
            java.lang.String r9 = "javaText(...)"
            kotlin.jvm.internal.l.f(r8, r9)
            return r8
    }

    public static /* synthetic */ org.bytedeco.javacpp.tools.Info makeGuaranteedTaskInfo$default(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, com.apple.mediaservices.amskit.bindings.StorageType r11, java.lang.String r12, boolean r13, int r14, java.lang.Object r15) {
            r0 = r14 & 2
            if (r0 == 0) goto L9
            java.lang.String r0 = getLastNamespace(r7)
            goto La
        L9:
            r0 = r8
        La:
            r1 = r14 & 4
            if (r1 == 0) goto L10
            r1 = r0
            goto L11
        L10:
            r1 = r9
        L11:
            r2 = r14 & 8
            if (r2 == 0) goto L17
            r2 = r1
            goto L18
        L17:
            r2 = r10
        L18:
            r3 = r14 & 16
            if (r3 == 0) goto L1f
            com.apple.mediaservices.amskit.bindings.StorageType$Value r3 = com.apple.mediaservices.amskit.bindings.StorageType.Value.INSTANCE
            goto L20
        L1f:
            r3 = r11
        L20:
            r4 = r14 & 32
            if (r4 == 0) goto L2b
            java.lang.String r4 = "GuaranteedTask"
            java.lang.String r4 = A.c.d(r1, r4)
            goto L2c
        L2b:
            r4 = r12
        L2c:
            r5 = r14 & 64
            if (r5 == 0) goto L3a
            r5 = 0
            r15 = r5
        L32:
            r8 = r6
            r9 = r7
            r10 = r0
            r11 = r1
            r12 = r2
            r13 = r3
            r14 = r4
            goto L3c
        L3a:
            r15 = r13
            goto L32
        L3c:
            org.bytedeco.javacpp.tools.Info r0 = makeGuaranteedTaskInfo(r8, r9, r10, r11, r12, r13, r14, r15)
            return r0
    }

    public static final org.bytedeco.javacpp.tools.Info makeTaskAndExpectedInfo(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, com.apple.mediaservices.amskit.bindings.StorageType r19, java.lang.String r20, java.lang.String r21, boolean r22, java.lang.String r23, java.lang.String r24, java.lang.String[] r25) {
            r4 = r18
            r12 = r25
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r14, r0)
            java.lang.String r0 = "cppName"
            kotlin.jvm.internal.l.g(r15, r0)
            java.lang.String r0 = "javaName"
            r2 = r16
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "baseName"
            r3 = r17
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "inheritedType"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "storageType"
            r6 = r19
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "expectedName"
            r5 = r20
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "taskName"
            r13 = r21
            kotlin.jvm.internal.l.g(r13, r0)
            java.lang.String r0 = "extraNames"
            kotlin.jvm.internal.l.g(r12, r0)
            r10 = 256(0x100, float:3.59E-43)
            r11 = 0
            r9 = 0
            r0 = r14
            r1 = r15
            r7 = r23
            r8 = r24
            makeExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            if (r7 != 0) goto L4e
            com.apple.mediaservices.amskit.bindings.ErrorType$DefaultError r0 = com.apple.mediaservices.amskit.bindings.ErrorType.DefaultError.INSTANCE
        L4c:
            r7 = r0
            goto L54
        L4e:
            com.apple.mediaservices.amskit.bindings.ErrorType$CustomErrorType r0 = new com.apple.mediaservices.amskit.bindings.ErrorType$CustomErrorType
            r0.<init>(r7)
            goto L4c
        L54:
            java.lang.String r0 = "NativeExpected<"
            r1 = 62
            java.lang.String r0 = J3.J.c(r1, r0, r4)
            r1 = r15
            r3 = r19
            r5 = r20
            r6 = r22
            r2 = r4
            r4 = r0
            r0 = r13
            java.lang.String r2 = buildTaskBase(r0, r1, r2, r3, r4, r5, r6, r7)
            java.lang.String r0 = "void"
            boolean r0 = r15.equals(r0)
            r3 = 2
            if (r0 == 0) goto L91
            i6.q r0 = new i6.q
            r0.<init>(r3)
            java.lang.String r4 = "AMSCore::Task<>"
            r0.a(r4)
            r0.b(r12)
            java.lang.Object r0 = r0.f59666a
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r4 = r0.size()
            java.lang.String[] r4 = new java.lang.String[r4]
            java.lang.Object[] r0 = r0.toArray(r4)
            java.lang.String[] r0 = (java.lang.String[]) r0
            r12 = r0
        L91:
            i6.q r0 = new i6.q
            r0.<init>(r3)
            java.lang.String r3 = "AMSCore::Task"
            java.lang.String r15 = templateKey(r3, r15)
            r0.a(r15)
            r0.b(r12)
            java.lang.Object r15 = r0.f59666a
            java.util.ArrayList r15 = (java.util.ArrayList) r15
            int r0 = r15.size()
            java.lang.String[] r0 = new java.lang.String[r0]
            java.lang.Object[] r15 = r15.toArray(r0)
            java.lang.String[] r15 = (java.lang.String[]) r15
            org.bytedeco.javacpp.tools.Info r14 = r14.Info(r15)
            java.lang.String[] r15 = new java.lang.String[]{r21}
            org.bytedeco.javacpp.tools.Info r14 = r14.pointerTypes(r15)
            r15 = 0
            org.bytedeco.javacpp.tools.Info r14 = r14.define(r15)
            org.bytedeco.javacpp.tools.Info r14 = r14.javaText(r2)
            java.lang.String r15 = "javaText(...)"
            kotlin.jvm.internal.l.f(r14, r15)
            return r14
    }

    public static /* synthetic */ org.bytedeco.javacpp.tools.Info makeTaskAndExpectedInfo$default(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, com.apple.mediaservices.amskit.bindings.StorageType r17, java.lang.String r18, java.lang.String r19, boolean r20, java.lang.String r21, java.lang.String r22, java.lang.String[] r23, int r24, java.lang.Object r25) {
            r0 = r24
            r1 = r0 & 2
            if (r1 == 0) goto La
            java.lang.String r14 = getLastNamespace(r13)
        La:
            r2 = r14
            r14 = r0 & 4
            if (r14 == 0) goto L11
            r3 = r2
            goto L12
        L11:
            r3 = r15
        L12:
            r14 = r0 & 8
            if (r14 == 0) goto L18
            r4 = r3
            goto L1a
        L18:
            r4 = r16
        L1a:
            r14 = r0 & 16
            if (r14 == 0) goto L22
            com.apple.mediaservices.amskit.bindings.StorageType$Value r14 = com.apple.mediaservices.amskit.bindings.StorageType.Value.INSTANCE
            r5 = r14
            goto L24
        L22:
            r5 = r17
        L24:
            r14 = r0 & 32
            if (r14 == 0) goto L30
            java.lang.String r14 = "Expected"
            java.lang.String r14 = A.b.e(r14, r3)
            r6 = r14
            goto L32
        L30:
            r6 = r18
        L32:
            r14 = r0 & 64
            if (r14 == 0) goto L3e
            java.lang.String r14 = "Task"
            java.lang.String r14 = A.c.d(r3, r14)
            r7 = r14
            goto L40
        L3e:
            r7 = r19
        L40:
            r14 = r0 & 128(0x80, float:1.8E-43)
            r15 = 0
            if (r14 == 0) goto L47
            r8 = r15
            goto L49
        L47:
            r8 = r20
        L49:
            r14 = r0 & 256(0x100, float:3.59E-43)
            r1 = 0
            if (r14 == 0) goto L50
            r9 = r1
            goto L52
        L50:
            r9 = r21
        L52:
            r14 = r0 & 512(0x200, float:7.17E-43)
            if (r14 == 0) goto L58
            r10 = r1
            goto L5a
        L58:
            r10 = r22
        L5a:
            r14 = r0 & 1024(0x400, float:1.435E-42)
            if (r14 == 0) goto L64
            java.lang.String[] r14 = new java.lang.String[r15]
            r11 = r14
        L61:
            r0 = r12
            r1 = r13
            goto L67
        L64:
            r11 = r23
            goto L61
        L67:
            org.bytedeco.javacpp.tools.Info r12 = makeTaskAndExpectedInfo(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r12
    }

    private static final java.lang.String templateKey(java.lang.String r2, java.lang.String r3) {
            r0 = 0
            java.lang.String r1 = ">"
            boolean r0 = Gj.w.x(r3, r1, r0)
            r1 = 60
            if (r0 == 0) goto L23
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r2)
            r0.append(r1)
            r0.append(r3)
            java.lang.String r2 = " >"
            r0.append(r2)
        L1e:
            java.lang.String r2 = r0.toString()
            return r2
        L23:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r2)
            r0.append(r1)
            r0.append(r3)
            r2 = 62
            r0.append(r2)
            goto L1e
    }
}
