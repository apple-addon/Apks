package p927w7;

import android.content.Context;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p064Ck.InterfaceC0710q;
import p151H0.C1853i;
import p438V0.C7017y;
import p592d1.InterfaceC18030a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21239r;
import p828q7.C21866j;
import p828q7.C21867k;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w7.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C24341V implements InterfaceC21239r<InterfaceC0710q, Boolean, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MediaEntity f82264a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C21867k f82265b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C21866j f82266c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f82267d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f82268e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC21222a<C7017y> f82269f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC21233l<Integer, Unit> f82270g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ boolean f82271h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f82272j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC21222a<Unit> f82273k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ InterfaceC18030a f82274l;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ InterfaceC21222a<Unit> f82275x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ Context f82276y;

    /* JADX WARN: Multi-variable type inference failed */
    public C24341V(MediaEntity mediaEntity, C21867k c21867k, C21866j c21866j, int i10, int i11, InterfaceC21222a<C7017y> interfaceC21222a, InterfaceC21233l<? super Integer, Unit> interfaceC21233l, boolean z10, boolean z11, InterfaceC21222a<Unit> interfaceC21222a2, InterfaceC18030a interfaceC18030a, InterfaceC21222a<Unit> interfaceC21222a3, Context context) {
        this.f82264a = mediaEntity;
        this.f82265b = c21867k;
        this.f82266c = c21866j;
        this.f82267d = i10;
        this.f82268e = i11;
        this.f82269f = interfaceC21222a;
        this.f82270g = interfaceC21233l;
        this.f82271h = z10;
        this.f82272j = z11;
        this.f82273k = interfaceC21222a2;
        this.f82274l = interfaceC18030a;
        this.f82275x = interfaceC21222a3;
        this.f82276y = context;
    }

    @Override // p803oi.InterfaceC21239r
    public final Unit invoke(InterfaceC0710q interfaceC0710q, Boolean bool, InterfaceC25604n interfaceC25604n, Integer num) {
        int i10;
        InterfaceC0710q ReorderableItem = interfaceC0710q;
        boolean zBooleanValue = bool.booleanValue();
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(ReorderableItem, "$this$ReorderableItem");
        if ((iIntValue & 6) == 0) {
            i10 = (interfaceC25604n2.mo31809O(ReorderableItem) ? 4 : 2) | iIntValue;
        } else {
            i10 = iIntValue;
        }
        if ((iIntValue & 48) == 0) {
            i10 |= interfaceC25604n2.mo31813c(zBooleanValue) ? 32 : 16;
        }
        int i11 = i10;
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            MediaEntity mediaEntity = this.f82264a;
            C24342W.m30542b(mediaEntity, this.f82265b, this.f82266c, this.f82267d, this.f82268e, zBooleanValue, this.f82269f, this.f82270g, this.f82271h, C1853i.m3073c(-370081314, true, new C24340U(this.f82272j, ReorderableItem, this.f82273k, this.f82274l, this.f82275x, this.f82276y, mediaEntity), interfaceC25604n2), interfaceC25604n2, ((i11 << 12) & 458752) | C16311C.ENCODING_PCM_32BIT);
        }
        return Unit.f64582a;
    }
}
