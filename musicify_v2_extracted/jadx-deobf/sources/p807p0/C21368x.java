package p807p0;

import ai.C8541r;
import android.content.Context;
import android.os.LocaleList;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import bi.C10077p;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p131G1.C1482b;
import p131G1.C1483c;
import p131G1.C1484d;
import p292Nj.C4101g;
import p537Zj.C8348c;
import p537Zj.C8349d;
import p625ei.InterfaceC18310e;
import p984z0.C25512C0;
import p984z0.C25519E1;
import p985z1.C25664W;

/* JADX INFO: renamed from: p0.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21368x implements InterfaceC21358s {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18310e f69416a;

    /* JADX INFO: renamed from: b */
    public final Context f69417b;

    /* JADX INFO: renamed from: c */
    public final EnumC21299C f69418c;

    /* JADX INFO: renamed from: d */
    public final C1483c f69419d;

    /* JADX INFO: renamed from: f */
    public TextClassifier f69421f;

    /* JADX INFO: renamed from: e */
    public final C8348c f69420e = C8349d.m10877a();

    /* JADX INFO: renamed from: g */
    public final C25512C0 f69422g = C0558f.m1093h(null);

    /* JADX INFO: renamed from: h */
    public final Object f69423h = new Object();

    public C21368x(InterfaceC18310e interfaceC18310e, Context context, EnumC21299C enumC21299C, C1483c c1483c) {
        this.f69416a = interfaceC18310e;
        this.f69417b = context;
        this.f69418c = enumC21299C;
        this.f69419d = c1483c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static final Object m28134d(C21368x c21368x, CharSequence charSequence, long j10, TextClassifier textClassifier, AbstractC18775c abstractC18775c) {
        C21360t c21360t;
        long j11;
        CharSequence charSequence2;
        TextClassifier textClassifier2;
        C8348c c8348c;
        TextClassification textClassificationClassifyText;
        long j12;
        CharSequence charSequence3;
        c21368x.getClass();
        if (abstractC18775c instanceof C21360t) {
            c21360t = (C21360t) abstractC18775c;
            int i10 = c21360t.f69388g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21360t.f69388g = i10 - Integer.MIN_VALUE;
            } else {
                c21360t = new C21360t(c21368x, abstractC18775c);
            }
        } else {
            c21360t = new C21360t(c21368x, abstractC18775c);
        }
        Object obj = c21360t.f69386e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c21360t.f69388g;
        C25512C0 c25512c0 = c21368x.f69422g;
        C8348c c8348c2 = c21368x.f69420e;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj);
                c21360t.f69382a = charSequence;
                c21360t.f69383b = textClassifier;
                c21360t.f69384c = c8348c2;
                j11 = j10;
                c21360t.f69385d = j11;
                c21360t.f69388g = 1;
                if (c8348c2.mo10873a(c21360t) != enumC18475a) {
                    charSequence2 = charSequence;
                    textClassifier2 = textClassifier;
                    c8348c = c8348c2;
                }
                return enumC18475a;
            }
            if (i11 == 1) {
                j11 = c21360t.f69385d;
                c8348c = c21360t.f69384c;
                textClassifier2 = (TextClassifier) c21360t.f69383b;
                charSequence2 = c21360t.f69382a;
                C8541r.m11034b(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j12 = c21360t.f69385d;
                c8348c2 = c21360t.f69384c;
                textClassificationClassifyText = (TextClassification) c21360t.f69383b;
                charSequence3 = c21360t.f69382a;
                C8541r.m11034b(obj);
            }
            try {
                c25512c0.setValue(new C21331e0(charSequence3, j12, textClassificationClassifyText));
                Unit unit = Unit.f64582a;
                return Unit.f64582a;
            } finally {
                c8348c2.mo10874b(null);
            }
            C21331e0 c21331e0 = (C21331e0) c25512c0.getValue();
            if (c21331e0 != null) {
                C25519E1 c25519e1 = C21372z.f69426a;
                if (C25664W.m31987c(j11, c21331e0.f69274b) && C19981l.m26521c(charSequence2, c21331e0.f69273a)) {
                    Unit unit2 = Unit.f64582a;
                    c8348c.mo10874b(null);
                    return unit2;
                }
            }
            Unit unit3 = Unit.f64582a;
            c8348c.mo10874b(null);
            textClassificationClassifyText = textClassifier2.classifyText(new TextClassification.Request.Builder(charSequence2, C25664W.m31991g(j11), C25664W.m31990f(j11)).setDefaultLocales(c21368x.m28135e()).build());
            c21360t.f69382a = charSequence2;
            c21360t.f69383b = textClassificationClassifyText;
            c21360t.f69384c = c8348c2;
            c21360t.f69385d = j11;
            c21360t.f69388g = 2;
            if (c8348c2.mo10873a(c21360t) != enumC18475a) {
                j12 = j11;
                charSequence3 = charSequence2;
                c25512c0.setValue(new C21331e0(charSequence3, j12, textClassificationClassifyText));
                Unit unit4 = Unit.f64582a;
                return Unit.f64582a;
            }
            return enumC18475a;
        } catch (Throwable th2) {
            c8348c.mo10874b(null);
            throw th2;
        }
    }

    @Override // p807p0.InterfaceC21358s
    /* JADX INFO: renamed from: a */
    public final Object mo28130a(CharSequence charSequence, long j10, AbstractC18781i abstractC18781i) throws Throwable {
        Object objM6224f;
        if (charSequence.length() == 0 || C25664W.m31988d(j10)) {
            objM6224f = Unit.f64582a;
        } else {
            objM6224f = C4101g.m6224f(this.f69416a, new C21364v(this, new C21362u(j10, charSequence, null, this), null), abstractC18781i);
        }
        return objM6224f == EnumC18475a.COROUTINE_SUSPENDED ? objM6224f : Unit.f64582a;
    }

    @Override // p807p0.InterfaceC21358s
    /* JADX INFO: renamed from: b */
    public final Object mo28131b(CharSequence charSequence, long j10, AbstractC18781i abstractC18781i) {
        if (charSequence.length() == 0 || C25664W.m31988d(j10)) {
            return null;
        }
        return C4101g.m6224f(this.f69416a, new C21364v(this, new C21366w(j10, charSequence, null, this), null), abstractC18781i);
    }

    @Override // p807p0.InterfaceC21358s
    /* JADX INFO: renamed from: c */
    public final Object mo28132c(CharSequence charSequence, long j10, AbstractC18781i abstractC18781i) throws Throwable {
        Object objM6224f;
        if (charSequence.length() == 0 || C25664W.m31988d(j10)) {
            objM6224f = Unit.f64582a;
        } else {
            objM6224f = C4101g.m6224f(this.f69416a, new C21364v(this, new C21362u(j10, charSequence, null, this), null), abstractC18781i);
        }
        return objM6224f == EnumC18475a.COROUTINE_SUSPENDED ? objM6224f : Unit.f64582a;
    }

    /* JADX INFO: renamed from: e */
    public final LocaleList m28135e() {
        C1483c c1483c = this.f69419d;
        if (c1483c == null) {
            return new LocaleList(C1484d.f4560a.m2543a().f4558a.get(0).f4556a);
        }
        ArrayList arrayList = new ArrayList(C10077p.m14397A(c1483c, 10));
        Iterator<C1482b> it = c1483c.f4558a.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().f4556a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        return new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length));
    }
}
