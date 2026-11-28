package p453w7;

import Ck.InterfaceC1032q;
import H0.i;
import V0.C2558y;
import android.content.Context;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import p308oi.a;
import p308oi.l;
import p308oi.r;
import p337q7.j;
import p337q7.k;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class V implements r<InterfaceC1032q, Boolean, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f80430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f80431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f80432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f80433d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f80434e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a<C2558y> f80435f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l<Integer, Unit> f80436g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f80437h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f80438j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ a<Unit> f80439k;
    public final /* synthetic */ p069d1.a l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ a<Unit> f80440x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ Context f80441y;

    /* JADX WARN: Multi-variable type inference failed */
    public V(MediaEntity mediaEntity, k kVar, j jVar, int i10, int i11, a<C2558y> aVar, l<? super Integer, Unit> lVar, boolean z10, boolean z11, a<Unit> aVar2, p069d1.a aVar3, a<Unit> aVar4, Context context) {
        this.f80430a = mediaEntity;
        this.f80431b = kVar;
        this.f80432c = jVar;
        this.f80433d = i10;
        this.f80434e = i11;
        this.f80435f = aVar;
        this.f80436g = lVar;
        this.f80437h = z10;
        this.f80438j = z11;
        this.f80439k = aVar2;
        this.l = aVar3;
        this.f80440x = aVar4;
        this.f80441y = context;
    }

    @Override // p308oi.r
    public final Unit invoke(InterfaceC1032q interfaceC1032q, Boolean bool, InterfaceC6988n interfaceC6988n, Integer num) {
        int i10;
        InterfaceC1032q ReorderableItem = interfaceC1032q;
        boolean zBooleanValue = bool.booleanValue();
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(ReorderableItem, "$this$ReorderableItem");
        if ((iIntValue & 6) == 0) {
            i10 = (interfaceC6988n2.O(ReorderableItem) ? 4 : 2) | iIntValue;
        } else {
            i10 = iIntValue;
        }
        if ((iIntValue & 48) == 0) {
            i10 |= interfaceC6988n2.c(zBooleanValue) ? 32 : 16;
        }
        int i11 = i10;
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            MediaEntity mediaEntity = this.f80430a;
            W.b(mediaEntity, this.f80431b, this.f80432c, this.f80433d, this.f80434e, zBooleanValue, this.f80435f, this.f80436g, this.f80437h, i.c(-370081314, true, new U(this.f80438j, ReorderableItem, this.f80439k, this.l, this.f80440x, this.f80441y, mediaEntity), interfaceC6988n2), interfaceC6988n2, ((i11 << 12) & 458752) | C.ENCODING_PCM_32BIT);
        }
        return Unit.f62964a;
    }
}
