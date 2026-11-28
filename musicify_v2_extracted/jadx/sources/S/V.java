package S;

import F.C1100h;
import Nj.C1699g;
import O4.C1810u;
import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.os.Bundle;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.C3569y;
import com.apple.android.music.common.EnumC3570z;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.fragment.MusicContentFragment;
import com.apple.android.music.common.views.C3547j0;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.google.android.material.internal.NavigationMenuView;
import com.google.android.material.navigation.NavigationView;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import p338q8.AbstractC5954j3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class V implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f18681c;

    public /* synthetic */ V(Object obj, int i10, Object obj2) {
        this.f18679a = i10;
        this.f18680b = obj;
        this.f18681c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x016d  */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        int iA;
        String str;
        String strB;
        EnumC3570z enumC3570z;
        String strP = null;
        int iD = 0;
        Object obj2 = this.f18681c;
        Object obj3 = this.f18680b;
        switch (this.f18679a) {
            case 0:
                p252m1.y0 y0Var = (p252m1.y0) obj;
                if (y0Var != null) {
                    C2046a0 c2046a0 = (C2046a0) obj2;
                    iD = c2046a0.d(y0Var);
                    iA = c2046a0.a(y0Var);
                } else {
                    iA = 0;
                }
                W w = (W) obj3;
                w.f18689g = new C1100h(C1100h.a(iD, iA));
                w.f18687e = y0Var;
                return Unit.f62964a;
            case 1:
                int i10 = MainActivity.f40503n1;
                if (!((Boolean) obj).booleanValue()) {
                    Ea.a.f3290a.getClass();
                    Intent intent = (Intent) obj3;
                    MainActivity activity = (MainActivity) obj2;
                    kotlin.jvm.internal.l.g(activity, "activity");
                    String stringExtra = intent.getStringExtra("query");
                    if (stringExtra != null && !Gj.A.Q(stringExtra)) {
                        Ea.a.C0036a c0036a = new Ea.a.C0036a(new WeakReference(activity));
                        Bundle extras = intent.getExtras();
                        Ea.b.f3295a.getClass();
                        Ea.b.f3300f = false;
                        Ea.b.f3297c = stringExtra;
                        if (stringExtra.length() == 0) {
                            Ea.b.f3297c = "music";
                        }
                        if (extras != null) {
                            Ea.b.l(extras);
                            String string = extras.getString("android.intent.extra.focus");
                            if (string != null) {
                                String string2 = extras.getString("android.intent.extra.user_query");
                                Ea.b.f3298d = string2;
                                if (string2 != null && Gj.A.F(string2, Relationship.PLAYLIST_RELATIONSHIP_KEY, false)) {
                                    string = "vnd.android.cursor.item/playlist";
                                }
                                Ea.b.c.Companion.getClass();
                                String strA = Ea.b.c.a.a(string);
                                if (strA != null) {
                                    if (extras.containsKey("android.intent.extra.artist")) {
                                        Ea.b.f3299e = extras.getString("android.intent.extra.artist");
                                    }
                                    if (strA.equals("PLAYLIST")) {
                                        if (extras.getString("android.intent.extra.title") != null) {
                                            strB = extras.getString("android.intent.extra.title");
                                        } else {
                                            String str2 = Ea.b.f3297c;
                                            strB = str2 != null ? Gj.w.B(str2, " playlist", "") : null;
                                        }
                                        Ea.b.f3297c = strB;
                                    }
                                } else if (extras.getString("android.intent.extra.title") != null) {
                                    Ea.b.f3297c = extras.getString("android.intent.extra.title");
                                }
                                str = strA;
                            } else {
                                str = null;
                            }
                        } else {
                            str = null;
                        }
                        String str3 = Ea.b.f3297c;
                        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                        C1699g.c(Ea.b.f3302h, null, null, new Ea.k(AppleMusicApplication.a.a(), str, c0036a, str3, null), 3);
                        p182ia.a.f59741a.getClass();
                        p182ia.a.c(c0036a);
                    }
                }
                return null;
            case 2:
                C3569y c3569y = (C3569y) obj;
                MainActivity mainActivity = (MainActivity) obj3;
                NavigationView navigationViewG1 = mainActivity != null ? mainActivity.g1() : null;
                if (navigationViewG1 != null) {
                    MusicContentFragment musicContentFragment = (MusicContentFragment) obj2;
                    AbstractC5954j3 abstractC5954j3 = (AbstractC5954j3) androidx.databinding.g.d(musicContentFragment.getLayoutInflater(), R.layout.drawer_nav_header, navigationViewG1, false, androidx.databinding.g.f30585b);
                    abstractC5954j3.g0(musicContentFragment.getViewLifecycleOwner());
                    abstractC5954j3.r0(musicContentFragment.r1().getLiveStatusBarHeight());
                    if (c3569y != null && (enumC3570z = c3569y.f42696a) != null) {
                        strP = enumC3570z.p();
                    }
                    abstractC5954j3.setTitle(strP);
                    abstractC5954j3.o0(false);
                    Context context = navigationViewG1.getContext();
                    kotlin.jvm.internal.l.f(context, "getContext(...)");
                    C3547j0 c3547j0 = new C3547j0(context);
                    c3547j0.setProgress(0.0f);
                    int color = navigationViewG1.getContext().getColor(R.color.key_color);
                    Paint paint = c3547j0.f64607a;
                    if (color != paint.getColor()) {
                        paint.setColor(color);
                        c3547j0.invalidateSelf();
                    }
                    abstractC5954j3.q0(c3547j0);
                    abstractC5954j3.p0(new D1.g(mainActivity, 6));
                    p365rf.l lVar = navigationViewG1.f54921j;
                    lVar.f75066b.addView(abstractC5954j3.f30564d);
                    NavigationMenuView navigationMenuView = lVar.f75064a;
                    navigationMenuView.setPadding(0, 0, 0, navigationMenuView.getPaddingBottom());
                }
                return Unit.f62964a;
            default:
                p090e0.g gVar = (p090e0.g) obj;
                ((p308oi.a) obj3).invoke();
                C1810u c1810u = (C1810u) obj2;
                if (c1810u != null ? ((Boolean) c1810u.invoke()).booleanValue() : true) {
                    gVar.close();
                }
                return Unit.f62964a;
        }
    }
}
