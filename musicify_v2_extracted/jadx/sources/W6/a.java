package W6;

import A.e;
import Dh.g;
import Xh.c;
import android.os.Process;
import android.util.Log;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.search.fragments.viewpager.C4064c;
import com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f24791a;

    public a(Search2LibraryFragment search2LibraryFragment) {
        this.f24791a = search2LibraryFragment;
    }

    public int a(int i10, String str, String str2, Throwable th2, boolean z10) {
        if (th2 != null && str2 != null) {
            StringBuilder sbE = e.e(str2, " : ");
            sbE.append(Log.getStackTraceString(th2));
            str2 = sbE.toString();
        }
        if (th2 != null && str2 == null) {
            str2 = Log.getStackTraceString(th2);
        }
        if (str2 == null || str2.length() == 0) {
            str2 = "";
        }
        String str3 = str2;
        ((Xh.a) this.f24791a).c(new V6.a(i10, Process.myTid(), Process.myPid(), str, str3, z10));
        return str3.getBytes().length;
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        boolean z10;
        c cVar;
        int i10 = Search2LibraryFragment.f48885o0;
        if (((Boolean) obj).booleanValue()) {
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            Search2LibraryFragment search2LibraryFragment = (Search2LibraryFragment) this.f24791a;
            C4064c c4064c = new C4064c(search2LibraryFragment);
            search2LibraryFragment.f48887g0 = c4064c;
            if (mediaLibraryD0 != null && (cVar = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37787q) != null) {
                cVar.i(p502yh.a.a()).d(c4064c);
            }
            z10 = true;
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }

    public a() {
        Xh.a aVar = new Xh.a();
        this.f24791a = aVar;
        aVar.l(Wh.a.f25062c);
    }
}
