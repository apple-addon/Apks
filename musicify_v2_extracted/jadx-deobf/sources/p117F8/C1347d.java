package p117F8;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p992z8.C25755a;

/* JADX INFO: renamed from: F8.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.download.v3.producer.DownloadablesFactoryImpl", m24904f = "DownloadablesFactoryImpl.kt", m24905l = {C13449BR.itemChecked, C13449BR.likeCount, C13449BR.navBarHeight, C13449BR.topPadding, 487, 498}, m24906m = "fetchAssetData")
public final class C1347d extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C1345b f4078a;

    /* JADX INFO: renamed from: b */
    public Object f4079b;

    /* JADX INFO: renamed from: c */
    public Object f4080c;

    /* JADX INFO: renamed from: d */
    public Object f4081d;

    /* JADX INFO: renamed from: e */
    public Object f4082e;

    /* JADX INFO: renamed from: f */
    public C25755a f4083f;

    /* JADX INFO: renamed from: g */
    public Object f4084g;

    /* JADX INFO: renamed from: h */
    public Object f4085h;

    /* JADX INFO: renamed from: j */
    public String f4086j;

    /* JADX INFO: renamed from: k */
    public String f4087k;

    /* JADX INFO: renamed from: l */
    public /* synthetic */ Object f4088l;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ C1345b f4089x;

    /* JADX INFO: renamed from: y */
    public int f4090y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1347d(C1345b c1345b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f4089x = c1345b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f4088l = obj;
        this.f4090y |= Integer.MIN_VALUE;
        return C1345b.m2265a(this.f4089x, null, null, null, null, this);
    }
}
