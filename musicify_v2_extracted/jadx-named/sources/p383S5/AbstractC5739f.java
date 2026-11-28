package p383S5;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import p258M5.AbstractC3639r;
import p443V5.C7046c;

/* JADX INFO: renamed from: S5.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5739f<T> extends AbstractC5742i<T> {

    /* JADX INFO: renamed from: f */
    public final C5738e f19368f;

    public AbstractC5739f(Context context, C7046c c7046c) {
        super(context, c7046c);
        this.f19368f = new C5738e(this);
    }

    @Override // p383S5.AbstractC5742i
    /* JADX INFO: renamed from: c */
    public final void mo8297c() {
        AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
        int i10 = C5740g.f19369a;
        abstractC3639rM5643a.getClass();
        this.f19374b.registerReceiver(this.f19368f, mo8295e());
    }

    @Override // p383S5.AbstractC5742i
    /* JADX INFO: renamed from: d */
    public final void mo8298d() {
        AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
        int i10 = C5740g.f19369a;
        abstractC3639rM5643a.getClass();
        this.f19374b.unregisterReceiver(this.f19368f);
    }

    /* JADX INFO: renamed from: e */
    public abstract IntentFilter mo8295e();

    /* JADX INFO: renamed from: f */
    public abstract void mo8296f(Intent intent);
}
