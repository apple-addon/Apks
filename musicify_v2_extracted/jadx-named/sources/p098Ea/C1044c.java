package p098Ea;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.jvm.internal.C19964F;

/* JADX INFO: renamed from: Ea.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.search.google.VoiceSearchHelper", m24904f = "VoiceSearchHelper.kt", m24905l = {737}, m24906m = "createQueueItemProviderForSong")
public final class C1044c extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C19964F f3319a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f3320b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1043b f3321c;

    /* JADX INFO: renamed from: d */
    public int f3322d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1044c(C1043b c1043b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f3321c = c1043b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f3320b = obj;
        this.f3322d |= Integer.MIN_VALUE;
        return C1043b.m1764a(this.f3321c, null, null, this);
    }
}
