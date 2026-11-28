package p464W6;

import android.os.Process;
import android.util.Log;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.search.fragments.viewpager.C14720c;
import com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment;
import p000A.C0004e;
import p083Dh.InterfaceC0875g;
import p444V6.C7047a;
import p475Wh.C7482a;
import p494Xh.C7845a;
import p494Xh.C7847c;
import p979yh.C25431a;

/* JADX INFO: renamed from: W6.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7418a implements InterfaceC0875g {

    /* JADX INFO: renamed from: a */
    public final Object f25121a;

    public C7418a(Search2LibraryFragment search2LibraryFragment) {
        this.f25121a = search2LibraryFragment;
    }

    /* JADX INFO: renamed from: a */
    public int m9859a(int i10, String str, String str2, Throwable th2, boolean z10) {
        if (th2 != null && str2 != null) {
            StringBuilder sbM32e = C0004e.m32e(str2, " : ");
            sbM32e.append(Log.getStackTraceString(th2));
            str2 = sbM32e.toString();
        }
        if (th2 != null && str2 == null) {
            str2 = Log.getStackTraceString(th2);
        }
        if (str2 == null || str2.length() == 0) {
            str2 = "";
        }
        String str3 = str2;
        ((C7845a) this.f25121a).mo1744c(new C7047a(i10, Process.myTid(), Process.myPid(), str, str3, z10));
        return str3.getBytes().length;
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        boolean z10;
        C7847c c7847c;
        int i10 = Search2LibraryFragment.f50250o0;
        if (((Boolean) obj).booleanValue()) {
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            Search2LibraryFragment search2LibraryFragment = (Search2LibraryFragment) this.f25121a;
            C14720c c14720c = new C14720c(search2LibraryFragment);
            search2LibraryFragment.f50252g0 = c14720c;
            if (mediaLibraryM15114d0 != null && (c7847c = ((C10503a) mediaLibraryM15114d0).f38381q) != null) {
                c7847c.m32278i(C25431a.m31570a()).mo32274d(c14720c);
            }
            z10 = true;
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }

    public C7418a() {
        C7845a c7845a = new C7845a();
        this.f25121a = c7845a;
        c7845a.m32280l(C7482a.f25399c);
    }
}
