package p796ob;

import com.apple.android.music.foothill.javanative.FPDIInterface;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: ob.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.foothill.FpdiSession", m24904f = "FpdiSession.kt", m24905l = {120, 127}, m24906m = "establishSession")
public final class C21170c extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C21169b f68927a;

    /* JADX INFO: renamed from: b */
    public FPDIInterface.FPDIContextRef f68928b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f68929c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C21169b f68930d;

    /* JADX INFO: renamed from: e */
    public int f68931e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21170c(C21169b c21169b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f68930d = c21169b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f68929c = obj;
        this.f68931e |= Integer.MIN_VALUE;
        return this.f68930d.m27863a(null, this);
    }
}
