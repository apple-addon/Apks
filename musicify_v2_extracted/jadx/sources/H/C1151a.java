package H;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.storeapi.model.BagConfig;
import java.util.Objects;

/* JADX INFO: renamed from: H.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1151a implements O3.n.b, Dh.e, Dh.g, rf.j.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5732a;

    public static BagConfig b() {
        return D1.v.e().d().lastBagConfig();
    }

    public static String c(RecyclerView recyclerView, StringBuilder sb2) {
        sb2.append(recyclerView.C());
        return sb2.toString();
    }

    public static String d(Class cls, StringBuilder sb2) {
        sb2.append(cls.getCanonicalName());
        return sb2.toString();
    }

    public static String e(StringBuilder sb2, float f10, char c10) {
        sb2.append(f10);
        sb2.append(c10);
        return sb2.toString();
    }

    public static String f(StringBuilder sb2, String str, char c10) {
        sb2.append(str);
        sb2.append(c10);
        return sb2.toString();
    }

    public static StringBuilder g(long j10, String str, String str2) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(j10);
        sb2.append(str2);
        return sb2;
    }

    public static StringBuilder h(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        return sb2;
    }

    public static void i(X0.a.b bVar, long j10) {
        bVar.a().g();
        bVar.h(j10);
    }

    @Override // rf.j.a
    public void a(ValueAnimator valueAnimator, View view) {
        view.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    @Override // Dh.e
    public void accept(Object obj) {
        switch (this.f5732a) {
            case 6:
                Objects.toString((com.apple.android.medialibrary.results.c) obj);
                break;
            default:
                ((Throwable) obj).getMessage();
                break;
        }
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        int i10 = LibraryDetailsPageFragment.f43795w0;
        return Kh.i.f11080a;
    }
}
