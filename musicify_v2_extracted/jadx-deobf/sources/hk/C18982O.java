package hk;

import ai.AbstractC8525b;
import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18780h;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p660gk.AbstractC18817l;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: hk.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "kotlinx.serialization.json.internal.JsonTreeReader$readDeepRecursive$1", m24904f = "JsonTreeReader.kt", m24905l = {115}, m24906m = "invokeSuspend")
public final class C18982O extends AbstractC18780h implements InterfaceC21238q<AbstractC8525b<Unit, AbstractC18817l>, Unit, Continuation<? super AbstractC18817l>, Object> {

    /* JADX INFO: renamed from: a */
    public int f60850a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ AbstractC8525b f60851b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C18984Q f60852c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18982O(C18984Q c18984q, Continuation<? super C18982O> continuation) {
        super(3, continuation);
        this.f60852c = c18984q;
    }

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(AbstractC8525b<Unit, AbstractC18817l> abstractC8525b, Unit unit, Continuation<? super AbstractC18817l> continuation) {
        C18982O c18982o = new C18982O(this.f60852c, continuation);
        c18982o.f60851b = abstractC8525b;
        return c18982o.invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f60850a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            AbstractC8525b abstractC8525b = this.f60851b;
            C18984Q c18984q = this.f60852c;
            AbstractC18993a abstractC18993a = c18984q.f60860a;
            byte bM25222w = abstractC18993a.m25222w();
            if (bM25222w == 1) {
                return c18984q.m25183d(true);
            }
            if (bM25222w == 0) {
                return c18984q.m25183d(false);
            }
            if (bM25222w != 6) {
                if (bM25222w == 8) {
                    return c18984q.m25182c();
                }
                AbstractC18993a.m25205r(abstractC18993a, "Can't begin reading element, unexpected token", 0, null, 6);
                throw null;
            }
            this.f60850a = 1;
            obj = C18984Q.m25180a(c18984q, abstractC8525b, this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return (AbstractC18817l) obj;
    }
}
