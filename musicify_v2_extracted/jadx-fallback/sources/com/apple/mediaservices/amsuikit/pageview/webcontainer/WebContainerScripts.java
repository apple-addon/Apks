package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\fH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\fH\u0000¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;", "", "Landroid/content/Context;", "context", "", "", "scripts", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "", "replaceUserScripts", "(Ljava/util/List;)Z", "LFj/i;", "getAllScripts$AMSUIKit_release", "()LFj/i;", "getAllScripts", "getUserScriptsOnly$AMSUIKit_release", "getUserScriptsOnly", "getScriptsAsHTMLTags", "()Ljava/lang/String;", "userScripts", "Ljava/util/List;", "hasLoadedCurrentUserScripts", "Z", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebContainerScripts {
    public static final int $stable = 8;
    private boolean hasLoadedCurrentUserScripts;
    private final java.util.List<java.lang.String> scripts;
    private java.util.List<java.lang.String> userScripts;

    public WebContainerScripts(android.content.Context r4, java.util.List<java.lang.String> r5) {
            r3 = this;
            r0 = 1
            java.lang.String r1 = "context"
            kotlin.jvm.internal.l.g(r4, r1)
            java.lang.String r1 = "scripts"
            kotlin.jvm.internal.l.g(r5, r1)
            r3.<init>()
            bi.x r1 = p042bi.x.f36258a
            r3.userScripts = r1
            int r1 = com.apple.applemediaservices.amsuikit.R.raw.js_ams_adaptor
            java.lang.String r4 = com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerScriptsKt.access$loadResourcesAsString(r4, r1)
            java.lang.String[] r4 = new java.lang.String[]{r4}
            Fj.i r4 = p042bi.n.L(r4)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            bi.u r5 = p042bi.v.Q(r5)
            r1 = 2
            Fj.i[] r1 = new Fj.i[r1]
            r2 = 0
            r1[r2] = r4
            r1[r0] = r5
            Fj.i r4 = p042bi.n.L(r1)
            Ec.a r5 = new Ec.a
            r5.<init>(r0)
            Fj.f r4 = Fj.p.v(r4, r5)
            java.util.List r4 = Fj.t.M(r4)
            r3.scripts = r4
            return
    }

    public static /* synthetic */ java.lang.CharSequence a(java.lang.String r0) {
            java.lang.CharSequence r0 = getScriptsAsHTMLTags$lambda$4(r0)
            return r0
    }

    private static final java.lang.CharSequence getScriptsAsHTMLTags$lambda$4(java.lang.String r2) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "<script>"
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = "</script>"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    public final Fj.i<java.lang.String> getAllScripts$AMSUIKit_release() {
            r1 = this;
            monitor-enter(r1)
            r0 = 1
            r1.hasLoadedCurrentUserScripts = r0     // Catch: java.lang.Throwable -> L1a
            java.util.List<java.lang.String> r0 = r1.userScripts     // Catch: java.lang.Throwable -> L1a
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch: java.lang.Throwable -> L1a
            bi.u r0 = p042bi.v.Q(r0)     // Catch: java.lang.Throwable -> L1a
            monitor-exit(r1)
            java.util.List<java.lang.String> r1 = r1.scripts
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            bi.u r1 = p042bi.v.Q(r1)
            Fj.f r1 = Fj.t.J(r1, r0)
            return r1
        L1a:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
    }

    public final java.lang.String getScriptsAsHTMLTags() {
            r3 = this;
            Fj.i r3 = r3.getAllScripts$AMSUIKit_release()
            com.apple.android.music.data.emoji.db.dao.d r0 = new com.apple.android.music.data.emoji.db.dao.d
            r1 = 2
            r0.<init>(r1)
            r1 = 30
            java.lang.String r2 = "\n"
            java.lang.String r3 = Fj.t.F(r3, r2, r0, r1)
            return r3
    }

    public final Fj.i<java.lang.String> getUserScriptsOnly$AMSUIKit_release() {
            r1 = this;
            monitor-enter(r1)
            r0 = 1
            r1.hasLoadedCurrentUserScripts = r0     // Catch: java.lang.Throwable -> Le
            java.util.List<java.lang.String> r0 = r1.userScripts     // Catch: java.lang.Throwable -> Le
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch: java.lang.Throwable -> Le
            bi.u r0 = p042bi.v.Q(r0)     // Catch: java.lang.Throwable -> Le
            monitor-exit(r1)
            return r0
        Le:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
    }

    public final boolean replaceUserScripts(java.util.List<java.lang.String> r2) {
            r1 = this;
            java.lang.String r0 = "scripts"
            kotlin.jvm.internal.l.g(r2, r0)
            monitor-enter(r1)
            r1.userScripts = r2     // Catch: java.lang.Throwable -> Lf
            boolean r2 = r1.hasLoadedCurrentUserScripts     // Catch: java.lang.Throwable -> Lf
            r0 = 0
            r1.hasLoadedCurrentUserScripts = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r1)
            return r2
        Lf:
            r2 = move-exception
            monitor-exit(r1)
            throw r2
    }
}
