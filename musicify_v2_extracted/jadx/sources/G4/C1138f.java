package G4;

import C3.C1004w;
import J3.InterfaceC1328b;
import R3.C1869t;
import Z3.InterfaceC2806n;
import android.content.Context;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.g0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.C3843p;
import com.apple.android.music.C4060s;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.library.fragments.Y;
import java.io.File;

/* JADX INFO: renamed from: G4.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1138f implements Z3.r, C1004w.a, Dh.e, Dh.g, g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4749a;

    public /* synthetic */ C1138f(int i10) {
        this.f4749a = i10;
    }

    public static tb.c.a b(Object obj) {
        p020ai.r.b(obj);
        return new tb.c.a();
    }

    @Override // Dh.e
    public void accept(Object obj) {
        switch (this.f4749a) {
            case 2:
                Hd.b bVar = N8.j.f13269h;
                return;
            case 5:
                int i10 = Y.f43965Z;
                return;
            default:
                synchronized (p379s8.k.class) {
                    try {
                        if (com.apple.android.medialibrary.library.a.d0() != null && ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).isReady()) {
                            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                            Context contextA = AppleMusicApplication.a.a();
                            File fileA = p379s8.k.a("1");
                            if (fileA != null && fileA.listFiles() != null) {
                                for (File file : fileA.listFiles()) {
                                    String name = file.getName();
                                    if (name.contains(".")) {
                                        name = name.substring(0, name.indexOf("."));
                                    }
                                    p379s8.k.d(contextA, file, name);
                                }
                                p522zh.m.g(0).i(Wh.a.f25062c).j(new C1135c(), Fh.a.f4432e);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
                return;
        }
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        return ((p434v6.e) obj).f77409b;
    }

    @Override // Z3.r
    public InterfaceC2806n[] createExtractors() {
        return new InterfaceC2806n[]{new C1139g()};
    }

    @Override // com.airbnb.epoxy.g0
    public void d(AbstractC3245w abstractC3245w, Object obj) {
        AlbumPageController.buildHeaderModelInternal$lambda$8$lambda$7((C3843p) abstractC3245w, (AbstractC3235l.a) obj);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }

    public /* synthetic */ C1138f(InterfaceC1328b.a aVar, C1869t c1869t) {
        this.f4749a = 1;
    }

    public /* synthetic */ C1138f(C4060s c4060s) {
        this.f4749a = 7;
    }
}
