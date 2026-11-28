package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import android.content.Context;
import com.apple.applemediaservices.amsuikit.R;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\fH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\fH\u0000¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;", "", "Landroid/content/Context;", "context", "", "", "scripts", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "", "replaceUserScripts", "(Ljava/util/List;)Z", "LFj/i;", "getAllScripts$AMSUIKit_release", "()LFj/i;", "getAllScripts", "getUserScriptsOnly$AMSUIKit_release", "getUserScriptsOnly", "getScriptsAsHTMLTags", "()Ljava/lang/String;", "userScripts", "Ljava/util/List;", "hasLoadedCurrentUserScripts", "Z", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebContainerScripts {
    public static final int $stable = 8;
    private boolean hasLoadedCurrentUserScripts;
    private final List<String> scripts;
    private List<String> userScripts;

    public WebContainerScripts(Context context, List<String> scripts) {
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(scripts, "scripts");
        this.userScripts = p042bi.x.f36258a;
        this.scripts = Fj.t.M(Fj.p.v(p042bi.n.L(new Fj.i[]{p042bi.n.L(new String[]{WebContainerScriptsKt.loadResourcesAsString(context, R.raw.js_ams_adaptor)}), p042bi.v.Q(scripts)}), new Ec.a(1)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getScriptsAsHTMLTags$lambda$4(String it) {
        kotlin.jvm.internal.l.g(it, "it");
        return "<script>" + it + "</script>";
    }

    public final Fj.i<String> getAllScripts$AMSUIKit_release() {
        p042bi.u uVarQ;
        synchronized (this) {
            this.hasLoadedCurrentUserScripts = true;
            uVarQ = p042bi.v.Q(this.userScripts);
        }
        return Fj.t.J(p042bi.v.Q(this.scripts), uVarQ);
    }

    public final String getScriptsAsHTMLTags() {
        return Fj.t.F(getAllScripts$AMSUIKit_release(), "\n", new com.apple.android.music.data.emoji.db.dao.d(2), 30);
    }

    public final Fj.i<String> getUserScriptsOnly$AMSUIKit_release() {
        p042bi.u uVarQ;
        synchronized (this) {
            this.hasLoadedCurrentUserScripts = true;
            uVarQ = p042bi.v.Q(this.userScripts);
        }
        return uVarQ;
    }

    public final boolean replaceUserScripts(List<String> scripts) {
        boolean z10;
        kotlin.jvm.internal.l.g(scripts, "scripts");
        synchronized (this) {
            this.userScripts = scripts;
            z10 = this.hasLoadedCurrentUserScripts;
            this.hasLoadedCurrentUserScripts = false;
        }
        return z10;
    }
}
