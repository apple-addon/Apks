package p523Z5;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p537Zj.C8354i;

/* JADX INFO: renamed from: Z5.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "coil.decode.BitmapFactoryDecoder", m24904f = "BitmapFactoryDecoder.kt", m24905l = {C13449BR.isInitialized, 46}, m24906m = "decode")
public final class C8216c extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f28559a;

    /* JADX INFO: renamed from: b */
    public C8354i f28560b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f28561c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C8215b f28562d;

    /* JADX INFO: renamed from: e */
    public int f28563e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8216c(C8215b c8215b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f28562d = c8215b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f28561c = obj;
        this.f28563e |= Integer.MIN_VALUE;
        return this.f28562d.mo10759a(this);
    }
}
