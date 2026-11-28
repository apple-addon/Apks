package p383S5;

import android.content.Context;
import kotlin.jvm.internal.C19981l;
import p341Q5.C4733f;
import p443V5.C7046c;

/* JADX INFO: renamed from: S5.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5749p {

    /* JADX INFO: renamed from: a */
    public final Context f19386a;

    /* JADX INFO: renamed from: b */
    public final AbstractC5742i<Boolean> f19387b;

    /* JADX INFO: renamed from: c */
    public final C5736c f19388c;

    /* JADX INFO: renamed from: d */
    public final AbstractC5742i<C4733f> f19389d;

    /* JADX INFO: renamed from: e */
    public final AbstractC5742i<Boolean> f19390e;

    public C5749p() {
        throw null;
    }

    public C5749p(Context context, C7046c c7046c) {
        Context applicationContext = context.getApplicationContext();
        C19981l.m26524f(applicationContext, "getApplicationContext(...)");
        C5734a c5734a = new C5734a(applicationContext, c7046c);
        Context applicationContext2 = context.getApplicationContext();
        C19981l.m26524f(applicationContext2, "getApplicationContext(...)");
        C5736c c5736c = new C5736c(applicationContext2, c7046c);
        Context applicationContext3 = context.getApplicationContext();
        C19981l.m26524f(applicationContext3, "getApplicationContext(...)");
        int i10 = C5746m.f19384a;
        C5745l c5745l = new C5745l(applicationContext3, c7046c);
        Context applicationContext4 = context.getApplicationContext();
        C19981l.m26524f(applicationContext4, "getApplicationContext(...)");
        C5747n c5747n = new C5747n(applicationContext4, c7046c);
        this.f19386a = context;
        this.f19387b = c5734a;
        this.f19388c = c5736c;
        this.f19389d = c5745l;
        this.f19390e = c5747n;
    }
}
