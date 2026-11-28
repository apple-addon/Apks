package com.apple.mediaservices.amsuikit.pageview.webcontainer.webview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00112\u00020\u0001:\u0003\u0012\u0013\u0011B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003B\u001b\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0002\u0010\bJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0001\u0002\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;", "", "<init>", "()V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;Lek/b;Ldk/e;)V", "Companion", "StringValue", "ObjectValue", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$ObjectValue;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$StringValue;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public abstract class StringOrObject {
    private static final p020ai.k<p044bk.c<java.lang.Object>> $cachedSerializer$delegate = null;
    public static final int $stable = 0;
    public static final com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;", "serializer", "()Lbk/c;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        private final /* synthetic */ p044bk.c get$cachedSerializer() {
                r0 = this;
                ai.k r0 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject.access$get$cachedSerializer$delegate$cp()
                java.lang.Object r0 = r0.getValue()
                bk.c r0 = (p044bk.c) r0
                return r0
        }

        public final p044bk.c<com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject> serializer() {
                r0 = this;
                bk.c r0 = r0.get$cachedSerializer()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002%$B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0015¨\u0006&"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$ObjectValue;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;", "Lgk/y;", "content", "<init>", "(Lgk/y;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILgk/y;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$AMSUIKit_release", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$ObjectValue;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Lgk/y;", "copy", "(Lgk/y;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$ObjectValue;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lgk/y;", "getContent", "Companion", "$serializer", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @android.annotation.SuppressLint({"UnsafeOptInUsageError"})
    @p044bk.h
    public static final class ObjectValue extends com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject {
        public static final int $stable = 0;
        public static final com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject.ObjectValue.Companion Companion = null;
        private final gk.y content;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$ObjectValue$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$ObjectValue;", "serializer", "()Lbk/c;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public final p044bk.c<com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject.ObjectValue> serializer() {
                    r0 = this;
                    com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject$ObjectValue$$serializer r0 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject$ObjectValue$$serializer.INSTANCE
                    return r0
            }
        }

        static {
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject$ObjectValue$Companion r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject$ObjectValue$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject.ObjectValue.Companion = r0
                r0 = 8
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject.ObjectValue.$stable = r0
                return
        }

        public /* synthetic */ ObjectValue(int r3, gk.y r4, fk.k0 r5) {
                r2 = this;
                r0 = r3 & 1
                r1 = 1
                if (r1 != r0) goto Lb
                r2.<init>(r3, r5)
                r2.content = r4
                return
            Lb:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject$ObjectValue$$serializer r2 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject$ObjectValue$$serializer.INSTANCE
                dk.e r2 = r2.getDescriptor()
                Ji.e.h(r3, r1, r2)
                r2 = 0
                throw r2
        }

        public ObjectValue(gk.y r2) {
                r1 = this;
                java.lang.String r0 = "content"
                kotlin.jvm.internal.l.g(r2, r0)
                r0 = 0
                r1.<init>(r0)
                r1.content = r2
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject.ObjectValue copy$default(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject.ObjectValue r0, gk.y r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                gk.y r1 = r0.content
            L6:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject$ObjectValue r0 = r0.copy(r1)
                return r0
        }

        public static final /* synthetic */ void write$Self$AMSUIKit_release(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject.ObjectValue r2, ek.b r3, p088dk.e r4) {
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject.write$Self(r2, r3, r4)
                gk.A r0 = gk.A.f58892a
                gk.y r2 = r2.content
                r1 = 0
                r3.v(r4, r1, r0, r2)
                return
        }

        public final gk.y component1() {
                r0 = this;
                gk.y r0 = r0.content
                return r0
        }

        public final com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject.ObjectValue copy(gk.y r1) {
                r0 = this;
                java.lang.String r0 = "content"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject$ObjectValue r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject$ObjectValue
                r0.<init>(r1)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject.ObjectValue
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject$ObjectValue r4 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject.ObjectValue) r4
                gk.y r3 = r3.content
                gk.y r4 = r4.content
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final gk.y getContent() {
                r0 = this;
                gk.y r0 = r0.content
                return r0
        }

        public int hashCode() {
                r0 = this;
                gk.y r0 = r0.content
                java.util.Map<java.lang.String, gk.l> r0 = r0.f58943a
                int r0 = r0.hashCode()
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "ObjectValue(content="
                r0.<init>(r1)
                gk.y r2 = r2.content
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002#\"B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0015¨\u0006$"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$StringValue;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;", "", "content", "<init>", "(Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$AMSUIKit_release", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$StringValue;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$StringValue;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getContent", "Companion", "$serializer", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @android.annotation.SuppressLint({"UnsafeOptInUsageError"})
    @p044bk.h
    public static final class StringValue extends com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject {
        public static final int $stable = 0;
        public static final com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject.StringValue.Companion Companion = null;
        private final java.lang.String content;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$StringValue$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$StringValue;", "serializer", "()Lbk/c;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public final p044bk.c<com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject.StringValue> serializer() {
                    r0 = this;
                    com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject$StringValue$$serializer r0 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject$StringValue$$serializer.INSTANCE
                    return r0
            }
        }

        static {
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject$StringValue$Companion r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject$StringValue$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject.StringValue.Companion = r0
                return
        }

        public /* synthetic */ StringValue(int r3, java.lang.String r4, fk.k0 r5) {
                r2 = this;
                r0 = r3 & 1
                r1 = 1
                if (r1 != r0) goto Lb
                r2.<init>(r3, r5)
                r2.content = r4
                return
            Lb:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject$StringValue$$serializer r2 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject$StringValue$$serializer.INSTANCE
                dk.e r2 = r2.getDescriptor()
                Ji.e.h(r3, r1, r2)
                r2 = 0
                throw r2
        }

        public StringValue(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "content"
                kotlin.jvm.internal.l.g(r2, r0)
                r0 = 0
                r1.<init>(r0)
                r1.content = r2
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject.StringValue copy$default(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject.StringValue r0, java.lang.String r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                java.lang.String r1 = r0.content
            L6:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject$StringValue r0 = r0.copy(r1)
                return r0
        }

        public static final /* synthetic */ void write$Self$AMSUIKit_release(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject.StringValue r1, ek.b r2, p088dk.e r3) {
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject.write$Self(r1, r2, r3)
                r0 = 0
                java.lang.String r1 = r1.content
                r2.w0(r3, r0, r1)
                return
        }

        public final java.lang.String component1() {
                r0 = this;
                java.lang.String r0 = r0.content
                return r0
        }

        public final com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject.StringValue copy(java.lang.String r1) {
                r0 = this;
                java.lang.String r0 = "content"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject$StringValue r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject$StringValue
                r0.<init>(r1)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject.StringValue
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject$StringValue r4 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject.StringValue) r4
                java.lang.String r3 = r3.content
                java.lang.String r4 = r4.content
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final java.lang.String getContent() {
                r0 = this;
                java.lang.String r0 = r0.content
                return r0
        }

        public int hashCode() {
                r0 = this;
                java.lang.String r0 = r0.content
                int r0 = r0.hashCode()
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "StringValue(content="
                r0.<init>(r1)
                java.lang.String r2 = r2.content
                r1 = 41
                java.lang.String r2 = H.C1151a.f(r0, r2, r1)
                return r2
        }
    }

    static {
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject$Companion r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject.Companion = r0
            ai.m r0 = p020ai.m.PUBLICATION
            Rb.f r1 = new Rb.f
            r2 = 4
            r1.<init>(r2)
            ai.k r0 = p020ai.l.a(r0, r1)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject.$cachedSerializer$delegate = r0
            return
    }

    private StringOrObject() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ StringOrObject(int r1, fk.k0 r2) {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ StringOrObject(kotlin.jvm.internal.C5263g r1) {
            r0 = this;
            r0.<init>()
            return
    }

    private static final p044bk.c _init_$_anonymous_() {
            r0 = 1
            r1 = 2
            r2 = 0
            bk.g r3 = new bk.g
            kotlin.jvm.internal.H r4 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject> r5 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject.class
            vi.d r5 = r4.b(r5)
            java.lang.Class<com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject$ObjectValue> r6 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject.ObjectValue.class
            vi.d r6 = r4.b(r6)
            java.lang.Class<com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject$StringValue> r7 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject.StringValue.class
            vi.d r4 = r4.b(r7)
            vi.d[] r7 = new p445vi.d[r1]
            r7[r2] = r6
            r7[r0] = r4
            bk.c[] r1 = new p044bk.c[r1]
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject$ObjectValue$$serializer r4 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject$ObjectValue$$serializer.INSTANCE
            r1[r2] = r4
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject$StringValue$$serializer r4 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject$StringValue$$serializer.INSTANCE
            r1[r0] = r4
            java.lang.annotation.Annotation[] r0 = new java.lang.annotation.Annotation[r2]
            r3.<init>(r5, r7, r1, r0)
            return r3
    }

    public static /* synthetic */ p044bk.c a() {
            bk.c r0 = _init_$_anonymous_()
            return r0
    }

    public static final /* synthetic */ p020ai.k access$get$cachedSerializer$delegate$cp() {
            ai.k<bk.c<java.lang.Object>> r0 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject.$cachedSerializer$delegate
            return r0
    }

    public static final /* synthetic */ void write$Self(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject r0, ek.b r1, p088dk.e r2) {
            return
    }
}
