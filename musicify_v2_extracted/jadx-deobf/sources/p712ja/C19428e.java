package p712ja;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: ja.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.AppStatePreferencesManager", m24904f = "AppStatePreferencesManager.kt", m24905l = {1459, 1460, 1461, 1462, 1463, 1464, 1465, 1466, 1477}, m24906m = "clearAllPreferencesInternal")
public final class C19428e extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C19422c f62369a;

    /* JADX INFO: renamed from: b */
    public C19374E0 f62370b;

    /* JADX INFO: renamed from: c */
    public int f62371c;

    /* JADX INFO: renamed from: d */
    public long f62372d;

    /* JADX INFO: renamed from: e */
    public boolean f62373e;

    /* JADX INFO: renamed from: f */
    public boolean f62374f;

    /* JADX INFO: renamed from: g */
    public boolean f62375g;

    /* JADX INFO: renamed from: h */
    public boolean f62376h;

    /* JADX INFO: renamed from: j */
    public boolean f62377j;

    /* JADX INFO: renamed from: k */
    public /* synthetic */ Object f62378k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C19422c f62379l;

    /* JADX INFO: renamed from: x */
    public int f62380x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19428e(C19422c c19422c, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f62379l = c19422c;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f62378k = obj;
        this.f62380x |= Integer.MIN_VALUE;
        return C19422c.m25775a(this.f62379l, this);
    }
}
