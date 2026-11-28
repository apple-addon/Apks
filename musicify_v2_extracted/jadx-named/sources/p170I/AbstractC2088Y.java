package p170I;

import com.apple.android.music.playback.C13449BR;
import p019Aj.AbstractC0144C;
import p108F.C1175B;
import p108F.C1217l;

/* JADX INFO: renamed from: I.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2088Y<T, E extends AbstractC0144C> {

    /* JADX INFO: renamed from: a */
    public int f6754a = C13449BR.negativeOptionDrawable;

    /* JADX INFO: renamed from: b */
    public int f6755b;

    /* JADX INFO: renamed from: c */
    public final C1175B<E> f6756c;

    public AbstractC2088Y() {
        C1175B c1175b = C1217l.f3654a;
        this.f6756c = new C1175B<>();
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC0144C m3474a(int i10, Object obj) {
        C2086X.a aVar = new C2086X.a(obj);
        this.f6756c.m2002i(i10, aVar);
        return aVar;
    }
}
