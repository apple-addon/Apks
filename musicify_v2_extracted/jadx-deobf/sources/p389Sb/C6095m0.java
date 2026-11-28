package p389Sb;

import android.os.Handler;
import com.apple.android.music.player.fragment.PlayerMainFragment;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p196J4.RunnableC2791u2;
import p292Nj.InterfaceC4052G;
import p418U.C6509L;
import p418U.InterfaceC6526l;
import p419U0.C6543c;
import p683i1.C19081x;
import p803oi.InterfaceC21237p;
import p984z0.C25641z0;

/* JADX INFO: renamed from: Sb.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C6095m0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20573a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f20574b;

    public /* synthetic */ C6095m0(Object obj, int i10) {
        this.f20573a = i10;
        this.f20574b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x011a  */
    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        Object next;
        float fMo8800i;
        switch (this.f20573a) {
            case 0:
                C19081x change = (C19081x) obj;
                C19981l.m26525g(change, "change");
                change.m25297a();
                long j10 = ((C6543c) obj2).f22019a;
                C5948S0 c5948s0 = (C5948S0) this.f20574b;
                C25641z0 c25641z0 = c5948s0.f20036h;
                c5948s0.f20036h.mo31896o(Float.intBitsToFloat((int) (j10 & 4294967295L)) + c25641z0.mo31756a());
                InterfaceC6526l interfaceC6526lM8360b = c5948s0.m8360b();
                if (interfaceC6526lM8360b != null) {
                    float fM8361c = c5948s0.m8361c() + interfaceC6526lM8360b.mo8727a();
                    float size = interfaceC6526lM8360b.getSize() + fM8361c;
                    float f10 = ((size - fM8361c) / 2.0f) + fM8361c;
                    C6509L c6509l = c5948s0.f20029a;
                    Iterator<T> it = c6509l.m8759j().mo8799h().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            InterfaceC6526l interfaceC6526l = (InterfaceC6526l) next;
                            int iMo8727a = interfaceC6526l.mo8727a();
                            int size2 = interfaceC6526l.getSize() + interfaceC6526l.mo8727a();
                            int i10 = (int) f10;
                            if (iMo8727a > i10 || i10 > size2 || interfaceC6526lM8360b.getIndex() == interfaceC6526l.getIndex()) {
                            }
                        } else {
                            next = null;
                        }
                    }
                    InterfaceC6526l interfaceC6526l2 = (InterfaceC6526l) next;
                    if (interfaceC6526l2 != null) {
                        if (interfaceC6526lM8360b.getIndex() == c6509l.m8757h() || interfaceC6526l2.getIndex() == c6509l.m8757h()) {
                            c6509l.m8760k(c6509l.m8757h(), c6509l.m8758i());
                        }
                        c5948s0.f20031c.invoke(Integer.valueOf(interfaceC6526lM8360b.getIndex() - 5), Integer.valueOf(interfaceC6526l2.getIndex() - 5));
                        c5948s0.f20034f.setValue(Integer.valueOf(interfaceC6526l2.getIndex()));
                    } else {
                        if (c25641z0.mo31756a() > 0.0f) {
                            fMo8800i = size - c6509l.m8759j().mo8800i();
                            if (fMo8800i < 0.0f) {
                                fMo8800i = 0.0f;
                            }
                        } else if (c25641z0.mo31756a() < 0.0f) {
                            float fMo8803m = fM8361c - c6509l.m8759j().mo8803m();
                            if (fMo8803m > 0.0f) {
                                fMo8800i = 0.0f;
                            } else {
                                fMo8800i = fMo8803m;
                            }
                        } else {
                            fMo8800i = 0.0f;
                        }
                        if (fMo8800i != 0.0f) {
                            c5948s0.f20035g.mo6950e(Float.valueOf(fMo8800i));
                        }
                    }
                }
                break;
            default:
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) obj2;
                PlayerMainFragment playerMainFragment = (PlayerMainFragment) this.f20574b;
                Handler handler = playerMainFragment.f47914Y;
                if (handler != null) {
                    handler.post(new RunnableC2791u2(playerMainFragment, 2, interfaceC4052G));
                }
                break;
        }
        return Unit.f64582a;
    }
}
