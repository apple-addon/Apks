package p993z9;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: z9.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.others.MediaApiUrlUtil", m24904f = "MediaApiUrlUtil.kt", m24905l = {77}, m24906m = "fetchRegexMapIfNeeded")
public final class C25765c extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f89247a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C25764b f89248b;

    /* JADX INFO: renamed from: c */
    public int f89249c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25765c(C25764b c25764b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f89248b = c25764b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f89247a = obj;
        this.f89249c |= Integer.MIN_VALUE;
        C25764b c25764b = C25764b.f89235a;
        return this.f89248b.m32188a(this);
    }
}
