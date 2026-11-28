package p597d6;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.jvm.internal.C19964F;
import p688i6.C19102g;

/* JADX INFO: renamed from: d6.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "coil.intercept.EngineInterceptor", m24904f = "EngineInterceptor.kt", m24905l = {126, 130, C13449BR.foregroundDrawable}, m24906m = "execute")
public final class C18054c extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C18052a f58100a;

    /* JADX INFO: renamed from: b */
    public C19102g f58101b;

    /* JADX INFO: renamed from: c */
    public Object f58102c;

    /* JADX INFO: renamed from: d */
    public Object f58103d;

    /* JADX INFO: renamed from: e */
    public C19964F f58104e;

    /* JADX INFO: renamed from: f */
    public C19964F f58105f;

    /* JADX INFO: renamed from: g */
    public C19964F f58106g;

    /* JADX INFO: renamed from: h */
    public C19964F f58107h;

    /* JADX INFO: renamed from: j */
    public /* synthetic */ Object f58108j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C18052a f58109k;

    /* JADX INFO: renamed from: l */
    public int f58110l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18054c(C18052a c18052a, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f58109k = c18052a;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f58108j = obj;
        this.f58110l |= Integer.MIN_VALUE;
        return C18052a.m24067c(this.f58109k, null, null, null, null, this);
    }
}
