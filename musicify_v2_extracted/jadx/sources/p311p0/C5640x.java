package p311p0;

import C4.f;
import G1.b;
import G1.c;
import Nj.C1699g;
import Zj.d;
import android.content.Context;
import android.os.LocaleList;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.p;
import p108ei.e;
import p129fi.a;
import p150gi.i;
import p506z0.C0;
import p506z0.E1;
import p507z1.W;

/* JADX INFO: renamed from: p0.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5640x implements InterfaceC5635s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f67733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f67734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C f67735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f67736d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextClassifier f67738f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Zj.c f67737e = d.a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0 f67739g = f.h(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f67740h = new Object();

    public C5640x(e eVar, Context context, C c10, c cVar) {
        this.f67733a = eVar;
        this.f67734b = context;
        this.f67735c = c10;
        this.f67736d = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object d(C5640x c5640x, CharSequence charSequence, long j10, TextClassifier textClassifier, p150gi.c cVar) {
        C5636t c5636t;
        long j11;
        CharSequence charSequence2;
        TextClassifier textClassifier2;
        Zj.c cVar2;
        TextClassification textClassificationClassifyText;
        long j12;
        CharSequence charSequence3;
        c5640x.getClass();
        if (cVar instanceof C5636t) {
            c5636t = (C5636t) cVar;
            int i10 = c5636t.f67705g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c5636t.f67705g = i10 - Integer.MIN_VALUE;
            } else {
                c5636t = new C5636t(c5640x, cVar);
            }
        } else {
            c5636t = new C5636t(c5640x, cVar);
        }
        Object obj = c5636t.f67703e;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = c5636t.f67705g;
        C0 c10 = c5640x.f67739g;
        Zj.c cVar3 = c5640x.f67737e;
        try {
            if (i11 == 0) {
                r.b(obj);
                c5636t.f67699a = charSequence;
                c5636t.f67700b = textClassifier;
                c5636t.f67701c = cVar3;
                j11 = j10;
                c5636t.f67702d = j11;
                c5636t.f67705g = 1;
                if (cVar3.a(c5636t) != aVar) {
                    charSequence2 = charSequence;
                    textClassifier2 = textClassifier;
                    cVar2 = cVar3;
                }
                return aVar;
            }
            if (i11 == 1) {
                j11 = c5636t.f67702d;
                cVar2 = c5636t.f67701c;
                textClassifier2 = (TextClassifier) c5636t.f67700b;
                charSequence2 = c5636t.f67699a;
                r.b(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j12 = c5636t.f67702d;
                cVar3 = c5636t.f67701c;
                textClassificationClassifyText = (TextClassification) c5636t.f67700b;
                charSequence3 = c5636t.f67699a;
                r.b(obj);
            }
            try {
                c10.setValue(new e0(charSequence3, j12, textClassificationClassifyText));
                Unit unit = Unit.f62964a;
                return Unit.f62964a;
            } finally {
                cVar3.b(null);
            }
            e0 e0Var = (e0) c10.getValue();
            if (e0Var != null) {
                E1 e10 = C5642z.f67743a;
                if (W.c(j11, e0Var.f67594b) && l.c(charSequence2, e0Var.f67593a)) {
                    Unit unit2 = Unit.f62964a;
                    cVar2.b(null);
                    return unit2;
                }
            }
            Unit unit3 = Unit.f62964a;
            cVar2.b(null);
            textClassificationClassifyText = textClassifier2.classifyText(new TextClassification.Request.Builder(charSequence2, W.g(j11), W.f(j11)).setDefaultLocales(c5640x.e()).build());
            c5636t.f67699a = charSequence2;
            c5636t.f67700b = textClassificationClassifyText;
            c5636t.f67701c = cVar3;
            c5636t.f67702d = j11;
            c5636t.f67705g = 2;
            if (cVar3.a(c5636t) != aVar) {
                j12 = j11;
                charSequence3 = charSequence2;
                c10.setValue(new e0(charSequence3, j12, textClassificationClassifyText));
                Unit unit4 = Unit.f62964a;
                return Unit.f62964a;
            }
            return aVar;
        } catch (Throwable th2) {
            cVar2.b(null);
            throw th2;
        }
    }

    @Override // p311p0.InterfaceC5635s
    public final Object a(CharSequence charSequence, long j10, i iVar) throws Throwable {
        Object objF;
        if (charSequence.length() == 0 || W.d(j10)) {
            objF = Unit.f62964a;
        } else {
            objF = C1699g.f(this.f67733a, new C5638v(this, new C5637u(j10, charSequence, null, this), null), iVar);
        }
        return objF == a.COROUTINE_SUSPENDED ? objF : Unit.f62964a;
    }

    @Override // p311p0.InterfaceC5635s
    public final Object b(CharSequence charSequence, long j10, i iVar) {
        if (charSequence.length() == 0 || W.d(j10)) {
            return null;
        }
        return C1699g.f(this.f67733a, new C5638v(this, new C5639w(j10, charSequence, null, this), null), iVar);
    }

    @Override // p311p0.InterfaceC5635s
    public final Object c(CharSequence charSequence, long j10, i iVar) throws Throwable {
        Object objF;
        if (charSequence.length() == 0 || W.d(j10)) {
            objF = Unit.f62964a;
        } else {
            objF = C1699g.f(this.f67733a, new C5638v(this, new C5637u(j10, charSequence, null, this), null), iVar);
        }
        return objF == a.COROUTINE_SUSPENDED ? objF : Unit.f62964a;
    }

    public final LocaleList e() {
        c cVar = this.f67736d;
        if (cVar == null) {
            return new LocaleList(G1.d.f4540a.a().f4538a.get(0).f4536a);
        }
        ArrayList arrayList = new ArrayList(p.A(cVar, 10));
        Iterator<b> it = cVar.f4538a.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().f4536a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        return new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length));
    }
}
