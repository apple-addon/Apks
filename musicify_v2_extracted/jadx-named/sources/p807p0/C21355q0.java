package p807p0;

import ai.C8541r;
import android.content.ClipData;
import android.os.Parcel;
import android.text.Annotation;
import android.text.Spanned;
import bi.C10076o;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p067D1.AbstractC0751f;
import p067D1.C0759n;
import p067D1.C0760o;
import p067D1.C0761p;
import p089E1.C0953M;
import p131G1.C1483c;
import p214K1.C3069a;
import p214K1.C3077i;
import p214K1.C3080l;
import p292Nj.C4130u0;
import p292Nj.InterfaceC4052G;
import p295O1.C4302p;
import p356R.C4905b;
import p438V0.C6989e0;
import p438V0.C7017y;
import p558b0.C9657Z1;
import p558b0.EnumC9600G0;
import p803oi.InterfaceC21237p;
import p808p1.C21456j0;
import p808p1.InterfaceC21462l0;
import p985z1.C25654L;
import p985z1.C25664W;
import p985z1.C25672c;
import p985z1.C25674e;

/* JADX INFO: renamed from: p0.q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$paste$1", m24904f = "TextFieldSelectionManager.kt", m24905l = {923, 923}, m24906m = "invokeSuspend", m24907v = 1)
public final class C21355q0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f69372a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C21353p0 f69373b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21355q0(C21353p0 c21353p0, Continuation<? super C21355q0> continuation) {
        super(2, continuation);
        this.f69373b = c21353p0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C21355q0(this.f69373b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C21355q0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0141  */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x02c8, code lost:
    
        if (r0 == r3) goto L144;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objMo28188b;
        byte b10;
        Object c25672c;
        CharSequence text;
        byte b11;
        byte b12;
        byte b13 = 2;
        byte b14 = 1;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f69372a;
        C21353p0 c21353p0 = this.f69373b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC21462l0 interfaceC21462l0 = c21353p0.f69346h;
            if (interfaceC21462l0 != null) {
                this.f69372a = 1;
                objMo28188b = interfaceC21462l0.mo28188b();
                if (objMo28188b != enumC18475a) {
                }
                return enumC18475a;
            }
            return Unit.f64582a;
        }
        if (i10 == 1) {
            C8541r.m11034b(obj);
            objMo28188b = obj;
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            c25672c = obj;
            b10 = 1;
        }
        C25672c c25672c2 = (C25672c) c25672c;
        if (c25672c2 != null) {
            if (c21353p0.m28117j()) {
                C25672c.b bVar = new C25672c.b(C0953M.m1669j(c21353p0.m28121n(), c21353p0.m28121n().f3074a.f88265b.length()));
                bVar.m32019d(c25672c2);
                C25672c c25672cM32024i = bVar.m32024i();
                C25672c c25672cM1668i = C0953M.m1668i(c21353p0.m28121n(), c21353p0.m28121n().f3074a.f88265b.length());
                C25672c.b bVar2 = new C25672c.b(c25672cM32024i);
                bVar2.m32019d(c25672cM1668i);
                C25672c c25672cM32024i2 = bVar2.m32024i();
                int length = c25672c2.f88265b.length() + C25664W.m31991g(c21353p0.m28121n().f3075b);
                c21353p0.f69341c.invoke(C21353p0.m28111e(c25672cM32024i2, C4130u0.m6260d(length, length)));
                c21353p0.m28124q(EnumC9600G0.None);
                C9657Z1 c9657z1 = c21353p0.f69339a;
                if (c9657z1 != null) {
                    c9657z1.f34985f = b10;
                }
            }
            return Unit.f64582a;
        }
        return Unit.f64582a;
        C21456j0 c21456j0 = (C21456j0) objMo28188b;
        if (c21456j0 != null) {
            this.f69372a = 2;
            ClipData clipData = c21456j0.f69627a;
            byte b15 = 0;
            ClipData.Item itemAt = clipData.getItemAt(0);
            if (itemAt == null || (text = itemAt.getText()) == null) {
                b10 = 1;
                c25672c = null;
            } else if (text instanceof Spanned) {
                Spanned spanned = (Spanned) text;
                Annotation[] annotationArr = (Annotation[]) spanned.getSpans(0, spanned.length(), Annotation.class);
                ArrayList arrayList = new ArrayList();
                C19981l.m26525g(annotationArr, "<this>");
                int length2 = annotationArr.length - 1;
                if (length2 >= 0) {
                    int i11 = 0;
                    while (true) {
                        Annotation annotation = annotationArr[i11];
                        if (C19981l.m26521c(annotation.getKey(), "androidx.compose.text.SpanStyle")) {
                            int spanStart = spanned.getSpanStart(annotation);
                            int spanEnd = spanned.getSpanEnd(annotation);
                            C4905b c4905b = new C4905b(annotation.getValue());
                            long jM7134a = C7017y.f23612i;
                            long jM7134a2 = jM7134a;
                            long jM7135b = C4302p.f14592c;
                            long jM7135b2 = jM7135b;
                            C0761p c0761p = null;
                            C0759n c0759n = null;
                            C0760o c0760o = null;
                            String string = null;
                            C3069a c3069a = null;
                            C3080l c3080l = null;
                            C3077i c3077i = null;
                            C6989e0 c6989e0 = null;
                            while (true) {
                                Parcel parcel = c4905b.f16481a;
                                b15 = b15;
                                if (parcel.dataAvail() > b14) {
                                    byte b16 = parcel.readByte();
                                    if (b16 != b14) {
                                        if (b16 == b13) {
                                            if (parcel.dataAvail() >= 5) {
                                                jM7135b = c4905b.m7135b();
                                            }
                                        } else if (b16 == 3) {
                                            if (parcel.dataAvail() >= 4) {
                                                c0761p = new C0761p(parcel.readInt());
                                                b13 = 2;
                                            } else {
                                                b10 = b14;
                                                b11 = 2;
                                                arrayList.add(new C25672c.d(spanStart, spanEnd, new C25654L(jM7134a, jM7135b, c0761p, c0759n, c0760o, (AbstractC0751f) null, string, jM7135b2, c3069a, c3080l, (C1483c) null, jM7134a2, c3077i, c6989e0, 49152)));
                                            }
                                        } else if (b16 == 4) {
                                            if (parcel.dataAvail() >= b14) {
                                                byte b17 = parcel.readByte();
                                                C0759n c0759n2 = new C0759n((b17 != 0 && b17 == b14) ? b14 : b15);
                                                b13 = 2;
                                                c0759n = c0759n2;
                                            } else {
                                                b10 = b14;
                                                b11 = 2;
                                                arrayList.add(new C25672c.d(spanStart, spanEnd, new C25654L(jM7134a, jM7135b, c0761p, c0759n, c0760o, (AbstractC0751f) null, string, jM7135b2, c3069a, c3080l, (C1483c) null, jM7134a2, c3077i, c6989e0, 49152)));
                                            }
                                        } else if (b16 != 5) {
                                            if (b16 == 6) {
                                                string = parcel.readString();
                                            } else if (b16 == 7) {
                                                if (parcel.dataAvail() >= 5) {
                                                    jM7135b2 = c4905b.m7135b();
                                                } else {
                                                    b10 = b14;
                                                    b11 = 2;
                                                    arrayList.add(new C25672c.d(spanStart, spanEnd, new C25654L(jM7134a, jM7135b, c0761p, c0759n, c0760o, (AbstractC0751f) null, string, jM7135b2, c3069a, c3080l, (C1483c) null, jM7134a2, c3077i, c6989e0, 49152)));
                                                }
                                            } else if (b16 != 8) {
                                                if (b16 == 9) {
                                                    if (parcel.dataAvail() >= 8) {
                                                        c3080l = new C3080l(parcel.readFloat(), parcel.readFloat());
                                                        b13 = 2;
                                                    }
                                                } else if (b16 == 10) {
                                                    if (parcel.dataAvail() >= 8) {
                                                        jM7134a2 = c4905b.m7134a();
                                                    }
                                                } else if (b16 != 11) {
                                                    b10 = b14;
                                                    b11 = 2;
                                                    if (b16 != 12) {
                                                        b15 = b15;
                                                        b13 = b11;
                                                        b14 = b10;
                                                    } else if (parcel.dataAvail() >= 20) {
                                                        text = text;
                                                        b13 = 2;
                                                        b14 = b10;
                                                        c6989e0 = new C6989e0(c4905b.m7134a(), (((long) Float.floatToRawIntBits(parcel.readFloat())) << 32) | (((long) Float.floatToRawIntBits(parcel.readFloat())) & 4294967295L), parcel.readFloat());
                                                    } else {
                                                        arrayList.add(new C25672c.d(spanStart, spanEnd, new C25654L(jM7134a, jM7135b, c0761p, c0759n, c0760o, (AbstractC0751f) null, string, jM7135b2, c3069a, c3080l, (C1483c) null, jM7134a2, c3077i, c6989e0, 49152)));
                                                    }
                                                } else if (parcel.dataAvail() >= 4) {
                                                    int i12 = parcel.readInt();
                                                    b11 = 2;
                                                    byte b18 = (i12 & 2) != 0 ? b14 : b15;
                                                    byte b19 = (i12 & b14) != 0 ? b14 : b15;
                                                    C3077i c3077i2 = C3077i.f9989d;
                                                    C3077i c3077i3 = C3077i.f9988c;
                                                    if (b18 == 0 || b19 == 0) {
                                                        b10 = b14;
                                                        if (b18 != 0) {
                                                            c3077i = c3077i2;
                                                        } else {
                                                            c3077i = b19 != 0 ? c3077i3 : C3077i.f9987b;
                                                        }
                                                    } else {
                                                        List listM14390t = C10076o.m14390t(c3077i2, c3077i3);
                                                        Integer numValueOf = Integer.valueOf(b15);
                                                        int size = listM14390t.size();
                                                        int i13 = b15;
                                                        while (i13 < size) {
                                                            numValueOf = Integer.valueOf(((C3077i) listM14390t.get(i13)).f9990a | numValueOf.intValue());
                                                            i13++;
                                                            b14 = b14;
                                                        }
                                                        b10 = b14;
                                                        c3077i = new C3077i(numValueOf.intValue());
                                                    }
                                                    b15 = b15;
                                                    b13 = b11;
                                                    b14 = b10;
                                                } else {
                                                    b10 = b14;
                                                    b11 = 2;
                                                    arrayList.add(new C25672c.d(spanStart, spanEnd, new C25654L(jM7134a, jM7135b, c0761p, c0759n, c0760o, (AbstractC0751f) null, string, jM7135b2, c3069a, c3080l, (C1483c) null, jM7134a2, c3077i, c6989e0, 49152)));
                                                }
                                                b10 = b14;
                                                b11 = 2;
                                                arrayList.add(new C25672c.d(spanStart, spanEnd, new C25654L(jM7134a, jM7135b, c0761p, c0759n, c0760o, (AbstractC0751f) null, string, jM7135b2, c3069a, c3080l, (C1483c) null, jM7134a2, c3077i, c6989e0, 49152)));
                                            } else if (parcel.dataAvail() >= 4) {
                                                b13 = 2;
                                                c3069a = new C3069a(parcel.readFloat());
                                            } else {
                                                b10 = b14;
                                                b11 = 2;
                                                arrayList.add(new C25672c.d(spanStart, spanEnd, new C25654L(jM7134a, jM7135b, c0761p, c0759n, c0760o, (AbstractC0751f) null, string, jM7135b2, c3069a, c3080l, (C1483c) null, jM7134a2, c3077i, c6989e0, 49152)));
                                            }
                                            b13 = 2;
                                        } else if (parcel.dataAvail() >= b14) {
                                            byte b20 = parcel.readByte();
                                            if (b20 == 0) {
                                                b12 = b15;
                                            } else if (b20 == b14) {
                                                b12 = 65535;
                                            } else if (b20 == 3) {
                                                b12 = 2;
                                            } else if (b20 == 2) {
                                                b12 = b14;
                                            } else {
                                                b12 = b15;
                                            }
                                            C0760o c0760o2 = new C0760o(b12);
                                            b13 = 2;
                                            c0760o = c0760o2;
                                        } else {
                                            b10 = b14;
                                            b11 = 2;
                                            arrayList.add(new C25672c.d(spanStart, spanEnd, new C25654L(jM7134a, jM7135b, c0761p, c0759n, c0760o, (AbstractC0751f) null, string, jM7135b2, c3069a, c3080l, (C1483c) null, jM7134a2, c3077i, c6989e0, 49152)));
                                        }
                                        b15 = b15;
                                    } else if (parcel.dataAvail() >= 8) {
                                        jM7134a = c4905b.m7134a();
                                        b15 = b15;
                                    }
                                }
                                b11 = b13;
                                b10 = b14;
                                arrayList.add(new C25672c.d(spanStart, spanEnd, new C25654L(jM7134a, jM7135b, c0761p, c0759n, c0760o, (AbstractC0751f) null, string, jM7135b2, c3069a, c3080l, (C1483c) null, jM7134a2, c3077i, c6989e0, 49152)));
                            }
                        } else {
                            b11 = b13;
                            b10 = b14;
                            b15 = b15;
                            text = text;
                        }
                        if (i11 == length2) {
                            break;
                        }
                        i11++;
                        text = text;
                        b13 = b11;
                        b14 = b10;
                        b15 = b15;
                    }
                } else {
                    text = text;
                    b10 = 1;
                }
                String string2 = text.toString();
                C25672c c25672c3 = C25674e.f88279a;
                c25672c = new C25672c(arrayList.isEmpty() ? null : arrayList, string2);
            } else {
                c25672c = new C25672c(text.toString());
                b10 = 1;
            }
        }
        return Unit.f64582a;
    }
}
