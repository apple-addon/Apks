package p057cb;

import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.replayinapp.ReplayRoomFragment;
import java.util.ArrayList;
import kotlin.Unit;
import p013ab.c;
import p308oi.a;
import p308oi.l;
import p331q0.M;
import p331q0.N;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class H0 implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f36716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f36717c;

    public /* synthetic */ H0(MediaEntity mediaEntity, l lVar) {
        this.f36715a = 1;
        this.f36716b = lVar;
        this.f36717c = mediaEntity;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f36715a) {
            case 0:
                c cVar = (c) this.f36717c;
                if (cVar != null) {
                    ((l) this.f36716b).invoke(cVar);
                }
                return Unit.f62964a;
            case 1:
                ((l) this.f36716b).invoke((MediaEntity) this.f36717c);
                return Unit.f62964a;
            case 2:
                ((a) this.f36717c).invoke();
                ((a) this.f36716b).invoke();
                return Unit.f62964a;
            case 3:
                return new M((N) this.f36717c, (l) this.f36716b);
            default:
                ((ReplayRoomFragment) this.f36717c).playTracks((ArrayList) this.f36716b, true);
                return Unit.f62964a;
        }
    }

    public /* synthetic */ H0(Object obj, int i10, Object obj2) {
        this.f36715a = i10;
        this.f36717c = obj;
        this.f36716b = obj2;
    }
}
