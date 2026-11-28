package p993z9;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: z9.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.others.MediaApiUrlUtil", m24904f = "MediaApiUrlUtil.kt", m24905l = {54}, m24906m = "parseUrlInformation")
public final class C25766d extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public String f89250a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f89251b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C25764b f89252c;

    /* JADX INFO: renamed from: d */
    public int f89253d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25766d(C25764b c25764b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f89252c = c25764b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f89251b = obj;
        this.f89253d |= Integer.MIN_VALUE;
        return this.f89252c.m32189c(null, this);
    }
}
