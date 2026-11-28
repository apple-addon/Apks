package p950x9;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: x9.l1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiSearchHintsImpl", m24904f = "MediaApiSearchHintsImpl.kt", m24905l = {61, 76, 79, 79}, m24906m = "getSearchHints")
public final class C25033l1 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f85350a;

    /* JADX INFO: renamed from: b */
    public String f85351b;

    /* JADX INFO: renamed from: c */
    public Object f85352c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f85353d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C25036m1 f85354e;

    /* JADX INFO: renamed from: f */
    public int f85355f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25033l1(C25036m1 c25036m1, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f85354e = c25036m1;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f85353d = obj;
        this.f85355f |= Integer.MIN_VALUE;
        return this.f85354e.mo31174a(null, null, null, null, null, null, this);
    }
}
