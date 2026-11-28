package p796ob;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: ob.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.foothill.MescalUtils", m24904f = "MescalUtils.kt", m24905l = {53, 58}, m24906m = "sign")
public final class C21179l extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f68973a;

    /* JADX INFO: renamed from: b */
    public byte[] f68974b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f68975c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C21172e f68976d;

    /* JADX INFO: renamed from: e */
    public int f68977e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21179l(C21172e c21172e, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f68976d = c21172e;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f68975c = obj;
        this.f68977e |= Integer.MIN_VALUE;
        return this.f68976d.m27873g(null, this);
    }
}
