package p134G4;

import ai.C8541r;
import android.content.Context;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10423g0;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.C13446p;
import com.apple.android.music.C14613s;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.library.fragments.C12735Y;
import java.io.File;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p1000zh.AbstractC25927m;
import p126Fh.C1434a;
import p163Hd.C1939b;
import p195J3.InterfaceC2489b;
import p282N8.C3938j;
import p360R3.C4997t;
import p475Wh.C7482a;
import p521Z3.InterfaceC8200n;
import p521Z3.InterfaceC8204r;
import p870s8.C23129k;
import p883tb.AbstractC23310c;
import p911v6.C23674e;

/* JADX INFO: renamed from: G4.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1524f implements InterfaceC8204r, C0549w.a, InterfaceC0873e, InterfaceC0875g, InterfaceC10423g0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4773a;

    public /* synthetic */ C1524f(int i10) {
        this.f4773a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC23310c.a m2628b(Object obj) {
        C8541r.m11034b(obj);
        return new AbstractC23310c.a();
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        switch (this.f4773a) {
            case 2:
                C1939b c1939b = C3938j.f13438h;
                return;
            case 5:
                int i10 = C12735Y.f45191Z;
                return;
            default:
                synchronized (C23129k.class) {
                    try {
                        if (C10503a.m15114d0() != null && ((C10503a) C10503a.m15114d0()).isReady()) {
                            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                            Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
                            File fileM29430a = C23129k.m29430a("1");
                            if (fileM29430a != null && fileM29430a.listFiles() != null) {
                                for (File file : fileM29430a.listFiles()) {
                                    String name = file.getName();
                                    if (name.contains(".")) {
                                        name = name.substring(0, name.indexOf("."));
                                    }
                                    C23129k.m29433d(contextM15193a, file, name);
                                }
                                AbstractC25927m.m32287g(0).m32294i(C7482a.f25399c).m32295j(new C1521c(), C1434a.f4452e);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
                return;
        }
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        return ((C23674e) obj).f79166b;
    }

    @Override // p521Z3.InterfaceC8204r
    public InterfaceC8200n[] createExtractors() {
        return new InterfaceC8200n[]{new C1525g()};
    }

    @Override // com.airbnb.epoxy.InterfaceC10423g0
    /* JADX INFO: renamed from: d */
    public void mo220d(AbstractC10469w abstractC10469w, Object obj) {
        AlbumPageController.buildHeaderModelInternal$lambda$8$lambda$7((C13446p) abstractC10469w, (AbstractC10432l.a) obj);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }

    public /* synthetic */ C1524f(InterfaceC2489b.a aVar, C4997t c4997t) {
        this.f4773a = 1;
    }

    public /* synthetic */ C1524f(C14613s c14613s) {
        this.f4773a = 7;
    }
}
