package p712ja;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: ja.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.EncryptedTokenStore", m24904f = "EncryptedTokenStore.kt", m24905l = {C13449BR.isDigitalMaster, C13449BR.isLive}, m24906m = "writeSuspending")
public final class C19395P extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f62118a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19402T f62119b;

    /* JADX INFO: renamed from: c */
    public int f62120c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19395P(C19402T c19402t, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f62119b = c19402t;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f62118a = obj;
        this.f62120c |= Integer.MIN_VALUE;
        C19402T c19402t = C19402T.f62131a;
        return this.f62119b.m25712g(null, null, this);
    }
}
