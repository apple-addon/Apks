package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u0000 \b2\u00020\u0001:\u0001\bJ\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\u0005H&¨\u0006\t"}, d2 = {"Lcom/apple/android/music/model/ContentTypeAware;", "", "getContentType", "", "isFolder", "", "isSmart", "isSmartGenius", "Companion", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ContentTypeAware {
    public static final com.apple.android.music.model.ContentTypeAware.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u007f\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0007¢\u0006\u0004\b\u000f\u0010\u0010JQ\u0010\u0015\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0004*\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/apple/android/music/model/ContentTypeAware$Companion;", "", "<init>", "()V", "T", "", "type", "Lkotlin/Function0;", "artistAction", "connectPostAction", "localNewPlaylistAction", "videoAction", "movieAction", "socialProfileAction", "defaultAction", "executeByContentType", "(ILoi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;)Ljava/lang/Object;", "Lcom/apple/android/music/model/ContentTypeAware;", "folderAction", "smartAction", "geniusAction", "executeByPlaylistType", "(Lcom/apple/android/music/model/ContentTypeAware;Loi/a;Loi/a;Loi/a;Loi/a;)Ljava/lang/Object;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ com.apple.android.music.model.ContentTypeAware.Companion $$INSTANCE = null;

        static {
                com.apple.android.music.model.ContentTypeAware$Companion r0 = new com.apple.android.music.model.ContentTypeAware$Companion
                r0.<init>()
                com.apple.android.music.model.ContentTypeAware.Companion.$$INSTANCE = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public final <T> T executeByContentType(int r1, p308oi.a<? extends T> r2, p308oi.a<? extends T> r3, p308oi.a<? extends T> r4, p308oi.a<? extends T> r5, p308oi.a<? extends T> r6, p308oi.a<? extends T> r7, p308oi.a<? extends T> r8) {
                r0 = this;
                java.lang.String r0 = "artistAction"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "connectPostAction"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "localNewPlaylistAction"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "videoAction"
                kotlin.jvm.internal.l.g(r5, r0)
                java.lang.String r0 = "movieAction"
                kotlin.jvm.internal.l.g(r6, r0)
                java.lang.String r0 = "socialProfileAction"
                kotlin.jvm.internal.l.g(r7, r0)
                java.lang.String r0 = "defaultAction"
                kotlin.jvm.internal.l.g(r8, r0)
                r0 = 2
                if (r1 == r0) goto L67
                r0 = 6
                if (r1 == r0) goto L62
                r0 = 14
                if (r1 == r0) goto L67
                r0 = 24
                if (r1 == r0) goto L5d
                r0 = 30
                if (r1 == r0) goto L58
                r0 = 33
                if (r1 == r0) goto L67
                r0 = 37
                if (r1 == r0) goto L53
                r0 = 43
                if (r1 == r0) goto L4e
                r0 = 26
                if (r1 == r0) goto L67
                r0 = 27
                if (r1 == r0) goto L67
                java.lang.Object r0 = r8.invoke()
                return r0
            L4e:
                java.lang.Object r0 = r4.invoke()
                return r0
            L53:
                java.lang.Object r0 = r7.invoke()
                return r0
            L58:
                java.lang.Object r0 = r6.invoke()
                return r0
            L5d:
                java.lang.Object r0 = r3.invoke()
                return r0
            L62:
                java.lang.Object r0 = r2.invoke()
                return r0
            L67:
                java.lang.Object r0 = r5.invoke()
                return r0
        }

        public final <T> T executeByPlaylistType(com.apple.android.music.model.ContentTypeAware r1, p308oi.a<? extends T> r2, p308oi.a<? extends T> r3, p308oi.a<? extends T> r4, p308oi.a<? extends T> r5) {
                r0 = this;
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "folderAction"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "smartAction"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "geniusAction"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "defaultAction"
                kotlin.jvm.internal.l.g(r5, r0)
                boolean r0 = r1.isFolder()
                if (r0 == 0) goto L24
                java.lang.Object r0 = r2.invoke()
                return r0
            L24:
                boolean r0 = r1.isSmart()
                if (r0 == 0) goto L2f
                java.lang.Object r0 = r3.invoke()
                return r0
            L2f:
                boolean r0 = r1.isSmartGenius()
                if (r0 == 0) goto L3a
                java.lang.Object r0 = r4.invoke()
                return r0
            L3a:
                java.lang.Object r0 = r5.invoke()
                return r0
        }
    }

    static {
            com.apple.android.music.model.ContentTypeAware$Companion r0 = com.apple.android.music.model.ContentTypeAware.Companion.$$INSTANCE
            com.apple.android.music.model.ContentTypeAware.Companion = r0
            return
    }

    static <T> T executeByContentType(int r9, p308oi.a<? extends T> r10, p308oi.a<? extends T> r11, p308oi.a<? extends T> r12, p308oi.a<? extends T> r13, p308oi.a<? extends T> r14, p308oi.a<? extends T> r15, p308oi.a<? extends T> r16) {
            com.apple.android.music.model.ContentTypeAware$Companion r0 = com.apple.android.music.model.ContentTypeAware.Companion
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            r8 = r16
            java.lang.Object r9 = r0.executeByContentType(r1, r2, r3, r4, r5, r6, r7, r8)
            return r9
    }

    static <T> T executeByPlaylistType(com.apple.android.music.model.ContentTypeAware r6, p308oi.a<? extends T> r7, p308oi.a<? extends T> r8, p308oi.a<? extends T> r9, p308oi.a<? extends T> r10) {
            com.apple.android.music.model.ContentTypeAware$Companion r0 = com.apple.android.music.model.ContentTypeAware.Companion
            r1 = r6
            r2 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            java.lang.Object r6 = r0.executeByPlaylistType(r1, r2, r3, r4, r5)
            return r6
    }

    int getContentType();

    boolean isFolder();

    boolean isSmart();

    boolean isSmartGenius();
}
