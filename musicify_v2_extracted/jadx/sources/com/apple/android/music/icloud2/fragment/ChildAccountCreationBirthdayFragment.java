package com.apple.android.music.icloud2.fragment;

import Nj.K;
import O1.q;
import S.C2062f1;
import S.C2076l;
import Sb.C2253o2;
import X.C2679f;
import android.content.Context;
import android.provider.Settings;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import p011a9.o;
import p024b0.D1;
import p033b9.AbstractC3088b;
import p033b9.B;
import p033b9.C3093g;
import p033b9.C3094h;
import p202ja.E0;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00048\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationBirthdayFragment;", "Lb9/b;", "<init>", "()V", "", "chosenDateMillis", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChildAccountCreationBirthdayFragment extends AbstractC3088b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f43318e = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Date f43319a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ChildAccountCreationBirthdayFragment f43320b;

        public a(Date date, ChildAccountCreationBirthdayFragment childAccountCreationBirthdayFragment) {
            this.f43319a = date;
            this.f43320b = childAccountCreationBirthdayFragment;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                String strS = q.s(interfaceC6988n2, R.string.confirm);
                Date date = this.f43319a;
                boolean z10 = date != null;
                interfaceC6988n2.P(-1993456807);
                boolean zC = interfaceC6988n2.C(date);
                ChildAccountCreationBirthdayFragment childAccountCreationBirthdayFragment = this.f43320b;
                boolean zO = zC | interfaceC6988n2.O(childAccountCreationBirthdayFragment);
                Object objA = interfaceC6988n2.A();
                if (zO || objA == InterfaceC6988n.a.f86081a) {
                    objA = new C3094h(date, 0, childAccountCreationBirthdayFragment);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                o.a(strS, z10, 0, (p308oi.a) objA, interfaceC6988n2, 0, 4);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p033b9.Z
    public final void s1(InterfaceC6988n interfaceC6988n, int i10) {
        String str;
        DateFormat dateFormat;
        int i11 = 1;
        interfaceC6988n.P(-835266684);
        Object[] objArr = new Object[0];
        interfaceC6988n.P(487579432);
        Object objA = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        if (objA == obj) {
            objA = new C3093g(0);
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) L0.d.d(objArr, (p308oi.a) objA, interfaceC6988n, 48);
        Long l = (Long) interfaceC7000t0.getValue();
        Date date = l != null ? new Date(l.longValue()) : null;
        String strS = q.s(interfaceC6988n, R.string.add_child_birthday_edit_hint);
        Object obj2 = (Long) interfaceC7000t0.getValue();
        interfaceC6988n.P(487589962);
        boolean zO = interfaceC6988n.O(obj2) | interfaceC6988n.O(strS);
        Object objA2 = interfaceC6988n.A();
        if (zO || objA2 == obj) {
            D1 d10 = new D1(interfaceC7000t0, 1);
            if (date != null) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                Context contextA = AppleMusicApplication.a.a();
                String string = Settings.System.getString(contextA.getContentResolver(), "date_format");
                if (string == null || string.length() == 0) {
                    dateFormat = android.text.format.DateFormat.getDateFormat(contextA);
                    if (dateFormat == null) {
                        dateFormat = new SimpleDateFormat("MM/dd/yyyy", Locale.getDefault());
                    }
                } else {
                    dateFormat = new SimpleDateFormat(string, Locale.getDefault());
                }
                String str2 = dateFormat.format(date);
                kotlin.jvm.internal.l.f(str2, "format(...)");
                str = str2;
            } else {
                str = null;
            }
            objA2 = Bd.c.l(new com.apple.android.music.settings2.model.b.a(null, Bd.c.l(new com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b(strS, null, false, str, null, new C2679f(this, date, d10, i11), 494)), null, 59));
            interfaceC6988n.t(objA2);
        }
        List list = (List) objA2;
        interfaceC6988n.J();
        O0.i iVarD = C2062f1.d(O0.i.a.f14365a, 1.0f);
        InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
        int iHashCode = Long.hashCode(interfaceC6988n.m());
        J0 j0Q = interfaceC6988n.q();
        O0.i iVarC = O0.h.c(iVarD, interfaceC6988n);
        InterfaceC5563g.f66765I.getClass();
        E.a aVar = InterfaceC5563g.a.f66767b;
        if (interfaceC6988n.k() == null) {
            K.g();
            throw null;
        }
        interfaceC6988n.G();
        if (interfaceC6988n.g()) {
            interfaceC6988n.H(aVar);
        } else {
            interfaceC6988n.r();
        }
        H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n);
        H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n);
        H1.a(interfaceC6988n, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
        H1.b(interfaceC6988n, InterfaceC5563g.a.f66773h);
        H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n);
        C2253o2.a(list, (E0) this.f35463b.getValue(), null, null, q.s(interfaceC6988n, R.string.add_child_confirm_birthday_actionbar), 0.0f, null, B.f35402a, H0.i.c(-536710014, true, new a(date, this), interfaceC6988n), interfaceC6988n, 113246208, 108);
        interfaceC6988n.u();
        interfaceC6988n.J();
    }
}
