package p712ja;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: ja.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.EncryptedTokenStore", m24904f = "EncryptedTokenStore.kt", m24905l = {C13449BR.hideSchedule, 189}, m24906m = "readSuspending")
public final class C19387L extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C19402T f62076a;

    /* JADX INFO: renamed from: b */
    public String f62077b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f62078c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C19402T f62079d;

    /* JADX INFO: renamed from: e */
    public int f62080e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19387L(C19402T c19402t, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f62079d = c19402t;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f62078c = obj;
        this.f62080e |= Integer.MIN_VALUE;
        C19402T c19402t = C19402T.f62131a;
        return this.f62079d.m25711e(null, this);
    }
}
