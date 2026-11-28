package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import android.content.Context;
import bi.C10075n;
import bi.C10082u;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.music.data.emoji.p584db.dao.C12327d;
import com.apple.applemediaservices.amsuikit.C15686R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p100Ec.C1058a;
import p128Fj.C1467p;
import p128Fj.C1471t;
import p128Fj.InterfaceC1460i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\fH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\fH\u0000¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015¨\u0006\u0018"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;", "", "Landroid/content/Context;", "context", "", "", "scripts", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "", "replaceUserScripts", "(Ljava/util/List;)Z", "LFj/i;", "getAllScripts$AMSUIKit_release", "()LFj/i;", "getAllScripts", "getUserScriptsOnly$AMSUIKit_release", "getUserScriptsOnly", "getScriptsAsHTMLTags", "()Ljava/lang/String;", "userScripts", "Ljava/util/List;", "hasLoadedCurrentUserScripts", "Z", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class WebContainerScripts {
    public static final int $stable = 8;
    private boolean hasLoadedCurrentUserScripts;
    private final List<String> scripts;
    private List<String> userScripts;

    public WebContainerScripts(Context context, List<String> scripts) {
        C19981l.m26525g(context, "context");
        C19981l.m26525g(scripts, "scripts");
        this.userScripts = C10085x.f36819a;
        this.scripts = C1471t.m2521M(C1467p.m2506v(C10075n.m14352L(new InterfaceC1460i[]{C10075n.m14352L(new String[]{WebContainerScriptsKt.loadResourcesAsString(context, C15686R.raw.js_ams_adaptor)}), C10083v.m14430Q(scripts)}), new C1058a(1)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getScriptsAsHTMLTags$lambda$4(String it) {
        C19981l.m26525g(it, "it");
        return "<script>" + it + "</script>";
    }

    public final InterfaceC1460i<String> getAllScripts$AMSUIKit_release() {
        C10082u c10082uM14430Q;
        synchronized (this) {
            this.hasLoadedCurrentUserScripts = true;
            c10082uM14430Q = C10083v.m14430Q(this.userScripts);
        }
        return C1471t.m2518J(C10083v.m14430Q(this.scripts), c10082uM14430Q);
    }

    public final String getScriptsAsHTMLTags() {
        return C1471t.m2514F(getAllScripts$AMSUIKit_release(), "\n", new C12327d(2), 30);
    }

    public final InterfaceC1460i<String> getUserScriptsOnly$AMSUIKit_release() {
        C10082u c10082uM14430Q;
        synchronized (this) {
            this.hasLoadedCurrentUserScripts = true;
            c10082uM14430Q = C10083v.m14430Q(this.userScripts);
        }
        return c10082uM14430Q;
    }

    public final boolean replaceUserScripts(List<String> scripts) {
        boolean z10;
        C19981l.m26525g(scripts, "scripts");
        synchronized (this) {
            this.userScripts = scripts;
            z10 = this.hasLoadedCurrentUserScripts;
            this.hasLoadedCurrentUserScripts = false;
        }
        return z10;
    }
}
