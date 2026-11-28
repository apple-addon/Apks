package p548a9;

import android.net.Uri;
import androidx.fragment.app.ActivityC9033t;
import bi.C10076o;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.navigation.deeplink.C13396d;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p293O.EnumC4150D0;
import p558b0.C9610J1;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: a9.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C8459p implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29316a;

    public /* synthetic */ C8459p(int i10) {
        this.f29316a = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f29316a) {
            case 0:
                ((Integer) obj2).getClass();
                C8462s.m10970b((InterfaceC25604n) obj, C13017o.m16738m(1));
                return Unit.f64582a;
            case 1:
                C9610J1 c9610j1 = (C9610J1) obj2;
                return C10076o.m14390t(Float.valueOf(c9610j1.f34795a.mo31756a()), Boolean.valueOf(((EnumC4150D0) c9610j1.f34800f.getValue()) == EnumC4150D0.Vertical));
            default:
                Uri uri = (Uri) obj;
                C19981l.m26525g(uri, "uri");
                C19981l.m26525g((ActivityC9033t) obj2, "<unused var>");
                int i10 = C13396d.f46854a;
                uri.toString();
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C8459p(int i10, byte b10) {
        this.f29316a = i10;
    }
}
