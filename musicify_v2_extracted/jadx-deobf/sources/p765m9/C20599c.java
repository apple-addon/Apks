package p765m9;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: m9.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.MediaApiSharedPreferencesImpl", m24904f = "MediaApiSharedPreferencesImpl.kt", m24905l = {114}, m24906m = "preloadTimestamps")
public final class C20599c extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C20598b f66825a;

    /* JADX INFO: renamed from: b */
    public String[] f66826b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f66827c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C20598b f66828d;

    /* JADX INFO: renamed from: e */
    public int f66829e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20599c(C20598b c20598b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f66828d = c20598b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f66827c = obj;
        this.f66829e |= Integer.MIN_VALUE;
        return this.f66828d.m27157k(null, this);
    }
}
