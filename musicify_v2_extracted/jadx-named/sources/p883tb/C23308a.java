package p883tb;

import com.apple.android.music.storeapi.modelprivate.Request;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: tb.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.operations.AMOperation$Builder$build$1", m24904f = "AMOperation.kt", m24905l = {105}, m24906m = "buildRequest")
public final class C23308a extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C23309b f77921a;

    /* JADX INFO: renamed from: b */
    public Request.Builder f77922b;

    /* JADX INFO: renamed from: c */
    public String f77923c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f77924d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C23309b f77925e;

    /* JADX INFO: renamed from: f */
    public int f77926f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23308a(C23309b c23309b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f77925e = c23309b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f77924d = obj;
        this.f77926f |= Integer.MIN_VALUE;
        return this.f77925e.m29615d(null, this);
    }
}
