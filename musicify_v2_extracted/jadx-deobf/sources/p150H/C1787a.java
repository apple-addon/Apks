package p150H;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.medialibrary.results.C10516c;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.storeapi.model.BagConfig;
import java.util.Objects;
import p067D1.C0767v;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p230Kh.C3328i;
import p297O3.C4331n;
import p478X0.C7564a;
import p855rf.C22970j;

/* JADX INFO: renamed from: H.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1787a implements C4331n.b, InterfaceC0873e, InterfaceC0875g, C22970j.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5778a;

    /* JADX INFO: renamed from: b */
    public static BagConfig m3016b() {
        return C0767v.m1394e().m26792d().lastBagConfig();
    }

    /* JADX INFO: renamed from: c */
    public static String m3017c(RecyclerView recyclerView, StringBuilder sb2) {
        sb2.append(recyclerView.m13444C());
        return sb2.toString();
    }

    /* JADX INFO: renamed from: d */
    public static String m3018d(Class cls, StringBuilder sb2) {
        sb2.append(cls.getCanonicalName());
        return sb2.toString();
    }

    /* JADX INFO: renamed from: e */
    public static String m3019e(StringBuilder sb2, float f10, char c10) {
        sb2.append(f10);
        sb2.append(c10);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: f */
    public static String m3020f(StringBuilder sb2, String str, char c10) {
        sb2.append(str);
        sb2.append(c10);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: g */
    public static StringBuilder m3021g(long j10, String str, String str2) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(j10);
        sb2.append(str2);
        return sb2;
    }

    /* JADX INFO: renamed from: h */
    public static StringBuilder m3022h(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        return sb2;
    }

    /* JADX INFO: renamed from: i */
    public static void m3023i(C7564a.b bVar, long j10) {
        bVar.m10019a().mo9412g();
        bVar.m10026h(j10);
    }

    @Override // p855rf.C22970j.a
    /* JADX INFO: renamed from: a */
    public void mo866a(ValueAnimator valueAnimator, View view) {
        view.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        switch (this.f5778a) {
            case 6:
                Objects.toString((C10516c) obj);
                break;
            default:
                ((Throwable) obj).getMessage();
                break;
        }
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        int i10 = LibraryDetailsPageFragment.f45021w0;
        return C3328i.f11205a;
    }
}
