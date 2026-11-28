package p469Wb;

import androidx.compose.p555ui.input.pointer.PointerInputEventHandler;
import fi.EnumC18475a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p293O.C4219i0;
import p476Wi.C7508v;
import p683i1.InterfaceC19043E;

/* JADX INFO: renamed from: Wb.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7458u implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C7435A f25284a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7456s f25285b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f25286c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC4052G f25287d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C7439b f25288e;

    public C7458u(C7435A c7435a, C7456s c7456s, int i10, InterfaceC4052G interfaceC4052G, C7439b c7439b) {
        this.f25284a = c7435a;
        this.f25285b = c7456s;
        this.f25286c = i10;
        this.f25287d = interfaceC4052G;
        this.f25288e = c7439b;
    }

    @Override // androidx.compose.p555ui.input.pointer.PointerInputEventHandler
    public final Object invoke(InterfaceC19043E interfaceC19043E, Continuation<? super Unit> continuation) {
        Object objM6373b = C4219i0.m6373b(interfaceC19043E, new C7460w(this.f25285b, this.f25286c, this.f25284a, new C7508v(1), this.f25287d, this.f25288e, null), continuation);
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        if (objM6373b != enumC18475a) {
            objM6373b = Unit.f64582a;
        }
        return objM6373b == enumC18475a ? objM6373b : Unit.f64582a;
    }
}
