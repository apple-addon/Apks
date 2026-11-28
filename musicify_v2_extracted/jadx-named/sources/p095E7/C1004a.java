package p095E7;

import kotlin.jvm.internal.C19981l;
import p196J4.C2806x;
import p298O4.C4393z;
import p345Q9.C4762f;
import p388Sa.C5773J;
import p692ia.C19132a;

/* JADX INFO: renamed from: E7.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1004a<T> implements C19132a.a {

    /* JADX INFO: renamed from: a */
    public final C4762f f3205a;

    /* JADX INFO: renamed from: b */
    public final C5773J f3206b;

    /* JADX INFO: renamed from: c */
    public final C4393z f3207c;

    public C1004a(C4762f c4762f, C5773J c5773j, C4393z c4393z) {
        this.f3205a = c4762f;
        this.f3206b = c5773j;
        this.f3207c = c4393z;
    }

    /* JADX INFO: renamed from: a */
    public final void m1727a() {
        Object objInvoke = this.f3205a.invoke();
        if (objInvoke == null) {
            return;
        }
        C19132a.f61309a.getClass();
        if (C19132a.f61314f == null) {
            return;
        }
        this.f3207c.invoke();
        try {
            this.f3206b.invoke(objInvoke);
        } catch (Exception unused) {
        }
    }

    @Override // p692ia.C19132a.a
    public final void onBrowserConnected(C2806x mediaBrowser) {
        C19981l.m26525g(mediaBrowser, "mediaBrowser");
        m1727a();
    }
}
