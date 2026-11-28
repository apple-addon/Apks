package p603dc;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.List;

/* JADX INFO: renamed from: dc.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.util.MediaUtil", m24904f = "MediaUtil.kt", m24905l = {17}, m24906m = "enrichMediaItems")
public final class C18090e extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public List f58238a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f58239b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C18091f f58240c;

    /* JADX INFO: renamed from: d */
    public int f58241d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18090e(C18091f c18091f, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f58240c = c18091f;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f58239b = obj;
        this.f58241d |= Integer.MIN_VALUE;
        return this.f58240c.m24081a(this, null, null);
    }
}
