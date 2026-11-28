package androidx.room;

import ai.C8541r;
import ci.C10366i;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p129G.C1477b;
import p149Gj.C1732w;
import p355Qj.C4881o0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;

/* JADX INFO: renamed from: androidx.room.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9495n implements InterfaceC4864g<Set<? extends String>> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C4881o0 f34283a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String[] f34284b;

    /* JADX INFO: renamed from: androidx.room.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC4866h f34285a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String[] f34286b;

        /* JADX INFO: renamed from: androidx.room.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.room.MultiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2", m24904f = "MultiInstanceInvalidationClient.android.kt", m24905l = {C13449BR.isMadeForYou}, m24906m = "emit")
        public static final class C26111a extends AbstractC18775c {

            /* JADX INFO: renamed from: a */
            public /* synthetic */ Object f34287a;

            /* JADX INFO: renamed from: b */
            public int f34288b;

            public C26111a(Continuation continuation) {
                super(continuation);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                this.f34287a = obj;
                this.f34288b |= Integer.MIN_VALUE;
                return a.this.emit(null, this);
            }
        }

        public a(InterfaceC4866h interfaceC4866h, String[] strArr) {
            this.f34285a = interfaceC4866h;
            this.f34286b = strArr;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            C26111a c26111a;
            if (continuation instanceof C26111a) {
                c26111a = (C26111a) continuation;
                int i10 = c26111a.f34288b;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c26111a.f34288b = i10 - Integer.MIN_VALUE;
                } else {
                    c26111a = new C26111a(continuation);
                }
            } else {
                c26111a = new C26111a(continuation);
            }
            Object obj2 = c26111a.f34287a;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = c26111a.f34288b;
            if (i11 == 0) {
                C8541r.m11034b(obj2);
                Set set = (Set) obj;
                C10366i c10366i = new C10366i();
                for (String str : this.f34286b) {
                    Iterator<T> it = set.iterator();
                    while (it.hasNext()) {
                        if (C1732w.m2980y(str, (String) it.next(), true)) {
                            c10366i.add(str);
                        }
                    }
                }
                C10366i c10366iM2531e = C1477b.m2531e(c10366i);
                if (c10366iM2531e.f37928a.isEmpty()) {
                    c10366iM2531e = null;
                }
                if (c10366iM2531e != null) {
                    c26111a.f34288b = 1;
                    if (this.f34285a.emit(c10366iM2531e, c26111a) == enumC18475a) {
                        return enumC18475a;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj2);
            }
            return Unit.f64582a;
        }
    }

    public C9495n(C4881o0 c4881o0, String[] strArr) {
        this.f34283a = c4881o0;
        this.f34284b = strArr;
    }

    @Override // p355Qj.InterfaceC4864g
    public final Object collect(InterfaceC4866h<? super Set<? extends String>> interfaceC4866h, Continuation continuation) throws Throwable {
        a aVar = new a(interfaceC4866h, this.f34284b);
        C4881o0 c4881o0 = this.f34283a;
        c4881o0.getClass();
        EnumC18475a enumC18475aM7109l = C4881o0.m7109l(c4881o0, aVar, continuation);
        return enumC18475aM7109l == EnumC18475a.COROUTINE_SUSPENDED ? enumC18475aM7109l : Unit.f64582a;
    }
}
