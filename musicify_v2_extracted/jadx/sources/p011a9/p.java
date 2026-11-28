package p011a9;

import O.D0;
import android.net.Uri;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.navigation.deeplink.C3835d;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p024b0.J1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28906a;

    public /* synthetic */ p(int i10) {
        this.f28906a = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f28906a) {
            case 0:
                ((Integer) obj2).getClass();
                s.b((InterfaceC6988n) obj, o.m(1));
                return Unit.f62964a;
            case 1:
                J1 j10 = (J1) obj2;
                return p042bi.o.t(Float.valueOf(j10.f34272a.a()), Boolean.valueOf(((D0) j10.f34277f.getValue()) == D0.Vertical));
            default:
                Uri uri = (Uri) obj;
                l.g(uri, "uri");
                l.g((ActivityC2871t) obj2, "<unused var>");
                int i10 = C3835d.f45606a;
                uri.toString();
                return Unit.f62964a;
        }
    }

    public /* synthetic */ p(int i10, byte b10) {
        this.f28906a = i10;
    }
}
