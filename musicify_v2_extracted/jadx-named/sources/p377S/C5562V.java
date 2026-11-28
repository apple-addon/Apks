package p377S;

import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.os.Bundle;
import androidx.databinding.C8878g;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.C12177y;
import com.apple.android.music.common.EnumC12179z;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.fragment.MusicContentFragment;
import com.apple.android.music.common.views.C12140j0;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.google.android.material.internal.NavigationMenuView;
import com.google.android.material.navigation.NavigationView;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p067D1.C0752g;
import p098Ea.C1042a;
import p098Ea.C1043b;
import p098Ea.C1052k;
import p108F.C1213h;
import p149Gj.C1708A;
import p149Gj.C1732w;
import p292Nj.C4101g;
import p298O4.C4388u;
import p610e0.InterfaceC18222g;
import p692ia.C19132a;
import p757m1.AbstractC20556y0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p829q8.AbstractC22476j3;
import p855rf.C22972l;

/* JADX INFO: renamed from: S.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5562V implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18920a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18921b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f18922c;

    public /* synthetic */ C5562V(Object obj, int i10, Object obj2) {
        this.f18920a = i10;
        this.f18921b = obj;
        this.f18922c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x016d  */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        int iMo8163a;
        String str;
        String strM2970B;
        EnumC12179z enumC12179z;
        String strM16209p = null;
        int iMo8166d = 0;
        Object obj2 = this.f18922c;
        Object obj3 = this.f18921b;
        switch (this.f18920a) {
            case 0:
                AbstractC20556y0 abstractC20556y0 = (AbstractC20556y0) obj;
                if (abstractC20556y0 != null) {
                    C5573a0 c5573a0 = (C5573a0) obj2;
                    iMo8166d = c5573a0.mo8166d(abstractC20556y0);
                    iMo8163a = c5573a0.mo8163a(abstractC20556y0);
                } else {
                    iMo8163a = 0;
                }
                C5564W c5564w = (C5564W) obj3;
                c5564w.f18930g = new C1213h(C1213h.m2113a(iMo8166d, iMo8163a));
                c5564w.f18928e = abstractC20556y0;
                return Unit.f64582a;
            case 1:
                int i10 = MainActivity.f41689n1;
                if (!((Boolean) obj).booleanValue()) {
                    C1042a.f3296a.getClass();
                    Intent intent = (Intent) obj3;
                    MainActivity activity = (MainActivity) obj2;
                    C19981l.m26525g(activity, "activity");
                    String stringExtra = intent.getStringExtra("query");
                    if (stringExtra != null && !C1708A.m2860Q(stringExtra)) {
                        C1042a.a aVar = new C1042a.a(new WeakReference(activity));
                        Bundle extras = intent.getExtras();
                        C1043b.f3301a.getClass();
                        C1043b.f3306f = false;
                        C1043b.f3303c = stringExtra;
                        if (stringExtra.length() == 0) {
                            C1043b.f3303c = "music";
                        }
                        if (extras != null) {
                            C1043b.m1775l(extras);
                            String string = extras.getString("android.intent.extra.focus");
                            if (string != null) {
                                String string2 = extras.getString("android.intent.extra.user_query");
                                C1043b.f3304d = string2;
                                if (string2 != null && C1708A.m2849F(string2, Relationship.PLAYLIST_RELATIONSHIP_KEY, false)) {
                                    string = "vnd.android.cursor.item/playlist";
                                }
                                C1043b.c.Companion.getClass();
                                String strM1780a = C1043b.c.a.m1780a(string);
                                if (strM1780a != null) {
                                    if (extras.containsKey("android.intent.extra.artist")) {
                                        C1043b.f3305e = extras.getString("android.intent.extra.artist");
                                    }
                                    if (strM1780a.equals("PLAYLIST")) {
                                        if (extras.getString("android.intent.extra.title") != null) {
                                            strM2970B = extras.getString("android.intent.extra.title");
                                        } else {
                                            String str2 = C1043b.f3303c;
                                            strM2970B = str2 != null ? C1732w.m2970B(str2, " playlist", "") : null;
                                        }
                                        C1043b.f3303c = strM2970B;
                                    }
                                } else if (extras.getString("android.intent.extra.title") != null) {
                                    C1043b.f3303c = extras.getString("android.intent.extra.title");
                                }
                                str = strM1780a;
                            } else {
                                str = null;
                            }
                        } else {
                            str = null;
                        }
                        String str3 = C1043b.f3303c;
                        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                        C4101g.m6221c(C1043b.f3308h, null, null, new C1052k(AppleMusicApplication.C10541a.m15193a(), str, aVar, str3, null), 3);
                        C19132a.f61309a.getClass();
                        C19132a.m25374c(aVar);
                    }
                }
                return null;
            case 2:
                C12177y c12177y = (C12177y) obj;
                MainActivity mainActivity = (MainActivity) obj3;
                NavigationView navigationViewM15795g1 = mainActivity != null ? mainActivity.m15795g1() : null;
                if (navigationViewM15795g1 != null) {
                    MusicContentFragment musicContentFragment = (MusicContentFragment) obj2;
                    AbstractC22476j3 abstractC22476j3 = (AbstractC22476j3) C8878g.m11715d(musicContentFragment.getLayoutInflater(), R.layout.drawer_nav_header, navigationViewM15795g1, false, C8878g.f31039b);
                    abstractC22476j3.mo11685g0(musicContentFragment.getViewLifecycleOwner());
                    abstractC22476j3.mo28946r0(musicContentFragment.m16030r1().getLiveStatusBarHeight());
                    if (c12177y != null && (enumC12179z = c12177y.f43902a) != null) {
                        strM16209p = enumC12179z.m16209p();
                    }
                    abstractC22476j3.setTitle(strM16209p);
                    abstractC22476j3.mo28943o0(false);
                    Context context = navigationViewM15795g1.getContext();
                    C19981l.m26524f(context, "getContext(...)");
                    C12140j0 c12140j0 = new C12140j0(context);
                    c12140j0.setProgress(0.0f);
                    int color = navigationViewM15795g1.getContext().getColor(R.color.key_color);
                    Paint paint = c12140j0.f66255a;
                    if (color != paint.getColor()) {
                        paint.setColor(color);
                        c12140j0.invalidateSelf();
                    }
                    abstractC22476j3.mo28945q0(c12140j0);
                    abstractC22476j3.mo28944p0(new C0752g(mainActivity, 6));
                    C22972l c22972l = navigationViewM15795g1.f56382j;
                    c22972l.f76790b.addView(abstractC22476j3.f31017d);
                    NavigationMenuView navigationMenuView = c22972l.f76788a;
                    navigationMenuView.setPadding(0, 0, 0, navigationMenuView.getPaddingBottom());
                }
                return Unit.f64582a;
            default:
                InterfaceC18222g interfaceC18222g = (InterfaceC18222g) obj;
                ((InterfaceC21222a) obj3).invoke();
                C4388u c4388u = (C4388u) obj2;
                if (c4388u != null ? ((Boolean) c4388u.invoke()).booleanValue() : true) {
                    interfaceC18222g.close();
                }
                return Unit.f64582a;
        }
    }
}
