package p950x9;

import com.google.android.gms.internal.cast.C16744f0;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: x9.q1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiSearchImpl", m24904f = "MediaApiSearchImpl.kt", m24905l = {93, 108, 111, 111}, m24906m = "getSearchResults")
public final class C25048q1 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f85417a;

    /* JADX INFO: renamed from: b */
    public String f85418b;

    /* JADX INFO: renamed from: c */
    public Object f85419c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f85420d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C16744f0 f85421e;

    /* JADX INFO: renamed from: f */
    public int f85422f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25048q1(C16744f0 c16744f0, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f85421e = c16744f0;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f85420d = obj;
        this.f85422f |= Integer.MIN_VALUE;
        return this.f85421e.m20531b(null, null, null, null, null, null, this);
    }
}
