package com.apple.android.music.player.fragment;

import ad.InterfaceC8487g;
import android.graphics.Bitmap;
import bd.InterfaceC9950i;
import com.apple.android.music.player.C13820g1;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19981l;
import p183Ic.EnumC2356a;
import p225Kc.C3276q;
import p446V8.C7055e;
import p803oi.InterfaceC21222a;
import p829q8.AbstractC22275Xf;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.I0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13676I0 implements InterfaceC8487g<Bitmap> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19960B f47728a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC22275Xf f47729b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21222a<Unit> f47730c;

    public C13676I0(C19960B c19960b, AbstractC22275Xf abstractC22275Xf, InterfaceC21222a<Unit> interfaceC21222a) {
        this.f47728a = c19960b;
        this.f47729b = abstractC22275Xf;
        this.f47730c = interfaceC21222a;
    }

    @Override // ad.InterfaceC8487g
    /* JADX INFO: renamed from: c */
    public final void mo10997c(Object obj, Object model, EnumC2356a dataSource, boolean z10) {
        Bitmap bitmap = (Bitmap) obj;
        C19981l.m26525g(model, "model");
        C19981l.m26525g(dataSource, "dataSource");
        String str = PlayerSongViewFragment.f47959t0;
        bitmap.getWidth();
        bitmap.getHeight();
        model.toString();
        if (z10) {
            AbstractC22275Xf abstractC22275Xf = this.f47729b;
            C13820g1.m17452a(abstractC22275Xf != null ? abstractC22275Xf.f73300b0 : null, abstractC22275Xf != null ? abstractC22275Xf.f73296X : null, abstractC22275Xf != null ? abstractC22275Xf.f73297Y : null, bitmap);
            this.f47730c.invoke();
        }
        this.f47728a.f64583a = !(model instanceof C7055e);
    }

    @Override // ad.InterfaceC8487g
    /* JADX INFO: renamed from: j */
    public final void mo11002j(C3276q c3276q, Object obj, InterfaceC9950i target) {
        C19981l.m26525g(target, "target");
        String str = PlayerSongViewFragment.f47959t0;
        Objects.toString(obj);
        this.f47728a.f64583a = true;
    }
}
