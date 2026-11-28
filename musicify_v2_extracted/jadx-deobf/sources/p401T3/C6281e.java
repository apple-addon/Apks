package p401T3;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import androidx.media3.exoplayer.AbstractC9198a;
import androidx.media3.exoplayer.C9200c;
import androidx.media3.exoplayer.InterfaceC9235k;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Objects;
import p000A.C0001b;
import p025B3.C0229a;
import p025B3.C0231c;
import p035Bd.C0354c;
import p046C2.C0476b;
import p047C3.C0519d0;
import p047C3.C0550x;
import p082Dg.C0865i;
import p112F3.C1255m;
import p134G4.C1517M;
import p154H3.C1889e;
import p154H3.C1890f;
import p174I3.C2209b0;
import p360R3.InterfaceC4999v;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p924w4.AbstractC24307m;
import p924w4.C24295a;
import p924w4.C24297c;
import p924w4.C24299e;
import p924w4.C24304j;
import p924w4.C24306l;
import p924w4.InterfaceC24303i;
import p924w4.InterfaceC24308n;
import p945x4.C24907a;
import p945x4.C24908b;
import p987z3.C25700A;
import p987z3.C25739r;

/* JADX INFO: renamed from: T3.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6281e extends AbstractC9198a implements Handler.Callback {

    /* JADX INFO: renamed from: U */
    public final C24295a f21081U;

    /* JADX INFO: renamed from: V */
    public final C1890f f21082V;

    /* JADX INFO: renamed from: W */
    public InterfaceC6277a f21083W;

    /* JADX INFO: renamed from: X */
    public final InterfaceC6280d.a f21084X;

    /* JADX INFO: renamed from: Y */
    public boolean f21085Y;

    /* JADX INFO: renamed from: Z */
    public int f21086Z;

    /* JADX INFO: renamed from: a0 */
    public InterfaceC24303i f21087a0;

    /* JADX INFO: renamed from: b0 */
    public C24306l f21088b0;

    /* JADX INFO: renamed from: c0 */
    public AbstractC24307m f21089c0;

    /* JADX INFO: renamed from: d0 */
    public AbstractC24307m f21090d0;

    /* JADX INFO: renamed from: e0 */
    public int f21091e0;

    /* JADX INFO: renamed from: f0 */
    public final Handler f21092f0;

    /* JADX INFO: renamed from: g0 */
    public final C9200c.b f21093g0;

    /* JADX INFO: renamed from: h0 */
    public final C2209b0 f21094h0;

    /* JADX INFO: renamed from: i0 */
    public boolean f21095i0;

    /* JADX INFO: renamed from: j0 */
    public boolean f21096j0;

    /* JADX INFO: renamed from: k0 */
    public C25739r f21097k0;

    /* JADX INFO: renamed from: l0 */
    public long f21098l0;

    /* JADX INFO: renamed from: m0 */
    public long f21099m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6281e(C9200c.b bVar, Looper looper) {
        Handler handler;
        super(3);
        InterfaceC6280d.a aVar = InterfaceC6280d.f21079a;
        this.f21093g0 = bVar;
        if (looper == null) {
            handler = null;
        } else {
            int i10 = C0519d0.f1713a;
            handler = new Handler(looper, this);
        }
        this.f21092f0 = handler;
        this.f21084X = aVar;
        this.f21081U = new C24295a();
        this.f21082V = new C1890f(1);
        this.f21094h0 = new C2209b0();
        this.f21099m0 = C16311C.TIME_UNSET;
        this.f21098l0 = C16311C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: A */
    public final long m8615A() {
        if (this.f21091e0 == -1) {
            return Long.MAX_VALUE;
        }
        this.f21089c0.getClass();
        if (this.f21091e0 >= this.f21089c0.getEventTimeCount()) {
            return Long.MAX_VALUE;
        }
        return this.f21089c0.getEventTime(this.f21091e0);
    }

    /* JADX INFO: renamed from: B */
    public final long m8616B(long j10) {
        C1255m.m2211y(j10 != C16311C.TIME_UNSET);
        return j10 - this.f32125l;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0055  */
    /* JADX WARN: Code duplicated, block: B:27:0x0074  */
    /* JADX INFO: renamed from: C */
    public final void m8617C() {
        C24299e c24299e;
        InterfaceC24303i c6278b;
        byte b10 = 1;
        this.f21085Y = true;
        C25739r c25739r = this.f21097k0;
        c25739r.getClass();
        InterfaceC6280d.a aVar = this.f21084X;
        aVar.getClass();
        String str = c25739r.f88847o;
        if (str != null) {
            int i10 = c25739r.f88821L;
            switch (str.hashCode()) {
                case 930165504:
                    b10 = !str.equals(MimeTypes.APPLICATION_MP4CEA608) ? (byte) -1 : (byte) 0;
                    break;
                case 1566015601:
                    if (!str.equals(MimeTypes.APPLICATION_CEA608)) {
                        b10 = -1;
                    }
                    break;
                case 1566016562:
                    b10 = !str.equals(MimeTypes.APPLICATION_CEA708) ? (byte) -1 : (byte) 2;
                    break;
                default:
                    b10 = -1;
                    break;
            }
            switch (b10) {
                case 0:
                case 1:
                    c6278b = new C24907a(i10);
                    break;
                case 2:
                    c6278b = new C24908b(i10, c25739r.f88850r);
                    break;
                default:
                    c24299e = aVar.f21080b;
                    if (c24299e.mo30516a(c25739r)) {
                        throw new IllegalArgumentException(C0001b.m5e("Attempted to create decoder for unsupported MIME type: ", str));
                    }
                    InterfaceC24308n interfaceC24308nMo30518c = c24299e.mo30518c(c25739r);
                    interfaceC24308nMo30518c.getClass().getSimpleName().concat("Decoder");
                    c6278b = new C6278b(interfaceC24308nMo30518c);
                    break;
                    break;
            }
        } else {
            c24299e = aVar.f21080b;
            if (c24299e.mo30516a(c25739r)) {
                throw new IllegalArgumentException(C0001b.m5e("Attempted to create decoder for unsupported MIME type: ", str));
            }
            InterfaceC24308n interfaceC24308nMo30518c2 = c24299e.mo30518c(c25739r);
            interfaceC24308nMo30518c2.getClass().getSimpleName().concat("Decoder");
            c6278b = new C6278b(interfaceC24308nMo30518c2);
        }
        this.f21087a0 = c6278b;
        c6278b.mo3178a(this.f32126x);
    }

    /* JADX INFO: renamed from: D */
    public final void m8618D() {
        this.f21088b0 = null;
        this.f21091e0 = -1;
        AbstractC24307m abstractC24307m = this.f21089c0;
        if (abstractC24307m != null) {
            abstractC24307m.mo3185n();
            this.f21089c0 = null;
        }
        AbstractC24307m abstractC24307m2 = this.f21090d0;
        if (abstractC24307m2 != null) {
            abstractC24307m2.mo3185n();
            this.f21090d0 = null;
        }
    }

    @Override // androidx.media3.exoplayer.InterfaceC9235k
    /* JADX INFO: renamed from: a */
    public final int mo5814a(C25739r c25739r) {
        if (!Objects.equals(c25739r.f88847o, "application/x-media3-cues")) {
            InterfaceC6280d.a aVar = this.f21084X;
            aVar.getClass();
            if (!aVar.f21080b.mo30516a(c25739r)) {
                String str = c25739r.f88847o;
                if (!Objects.equals(str, MimeTypes.APPLICATION_CEA608) && !Objects.equals(str, MimeTypes.APPLICATION_MP4CEA608) && !Objects.equals(str, MimeTypes.APPLICATION_CEA708)) {
                    return C25700A.m32067l(str) ? InterfaceC9235k.m13040e(1, 0, 0, 0) : InterfaceC9235k.m13040e(0, 0, 0, 0);
                }
            }
        }
        return InterfaceC9235k.m13040e(c25739r.f88825P == 0 ? 4 : 2, 0, 0, 0);
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j, androidx.media3.exoplayer.InterfaceC9235k
    public final String getName() {
        return "TextRenderer";
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        C0231c c0231c = (C0231c) message.obj;
        C6809l0 c6809l0 = c0231c.f853a;
        C9200c.b bVar = this.f21093g0;
        C9200c.this.f32202m.m1055f(27, new C0476b(c6809l0, 2));
        C9200c c9200c = C9200c.this;
        c9200c.f32185d0 = c0231c;
        c9200c.f32202m.m1055f(27, new C1517M(c0231c, 1));
        return true;
    }

    @Override // androidx.media3.exoplayer.AbstractC9198a, androidx.media3.exoplayer.InterfaceC9234j
    public final boolean isEnded() {
        return this.f21096j0;
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j
    public final boolean isReady() {
        C25739r c25739r = this.f21097k0;
        if (c25739r != null) {
            if (Objects.equals(c25739r.f88847o, "application/x-media3-cues")) {
                InterfaceC6277a interfaceC6277a = this.f21083W;
                interfaceC6277a.getClass();
                if (interfaceC6277a.mo1529d(this.f21098l0) == Long.MIN_VALUE) {
                    try {
                        maybeThrowStreamError();
                        return true;
                    } catch (IOException unused) {
                        return false;
                    }
                }
            } else {
                if (this.f21096j0) {
                    return false;
                }
                if (this.f21095i0) {
                    AbstractC24307m abstractC24307m = this.f21089c0;
                    long j10 = this.f21098l0;
                    if (abstractC24307m == null || abstractC24307m.getEventTimeCount() <= 0 || abstractC24307m.getEventTime(abstractC24307m.getEventTimeCount() - 1) <= j10) {
                        AbstractC24307m abstractC24307m2 = this.f21090d0;
                        long j11 = this.f21098l0;
                        if ((abstractC24307m2 == null || abstractC24307m2.getEventTimeCount() <= 0 || abstractC24307m2.getEventTime(abstractC24307m2.getEventTimeCount() - 1) <= j11) && this.f21088b0 != null) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.AbstractC9198a
    /* JADX INFO: renamed from: p */
    public final void mo4999p() {
        this.f21097k0 = null;
        this.f21099m0 = C16311C.TIME_UNSET;
        C0231c c0231c = new C0231c(m8616B(this.f21098l0), C6809l0.f23112e);
        Handler handler = this.f21092f0;
        if (handler != null) {
            handler.obtainMessage(1, c0231c).sendToTarget();
        } else {
            C9200c.b bVar = this.f21093g0;
            C9200c.this.f32202m.m1055f(27, new C0476b(c0231c.f853a, 2));
            C9200c c9200c = C9200c.this;
            c9200c.f32185d0 = c0231c;
            c9200c.f32202m.m1055f(27, new C1517M(c0231c, 1));
        }
        this.f21098l0 = C16311C.TIME_UNSET;
        if (this.f21087a0 != null) {
            m8618D();
            InterfaceC24303i interfaceC24303i = this.f21087a0;
            interfaceC24303i.getClass();
            interfaceC24303i.release();
            this.f21087a0 = null;
            this.f21086Z = 0;
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC9198a
    /* JADX INFO: renamed from: r */
    public final void mo5001r(long j10, boolean z10, boolean z11) {
        this.f21098l0 = j10;
        InterfaceC6277a interfaceC6277a = this.f21083W;
        if (interfaceC6277a != null) {
            interfaceC6277a.clear();
        }
        C0231c c0231c = new C0231c(m8616B(this.f21098l0), C6809l0.f23112e);
        Handler handler = this.f21092f0;
        if (handler != null) {
            handler.obtainMessage(1, c0231c).sendToTarget();
        } else {
            C9200c.b bVar = this.f21093g0;
            C9200c.this.f32202m.m1055f(27, new C0476b(c0231c.f853a, 2));
            C9200c c9200c = C9200c.this;
            c9200c.f32185d0 = c0231c;
            c9200c.f32202m.m1055f(27, new C1517M(c0231c, 1));
        }
        this.f21095i0 = false;
        this.f21096j0 = false;
        this.f21099m0 = C16311C.TIME_UNSET;
        C25739r c25739r = this.f21097k0;
        if (c25739r == null || Objects.equals(c25739r.f88847o, "application/x-media3-cues")) {
            return;
        }
        if (this.f21086Z == 0) {
            m8618D();
            InterfaceC24303i interfaceC24303i = this.f21087a0;
            interfaceC24303i.getClass();
            interfaceC24303i.flush();
            interfaceC24303i.mo3178a(this.f32126x);
            return;
        }
        m8618D();
        InterfaceC24303i interfaceC24303i2 = this.f21087a0;
        interfaceC24303i2.getClass();
        interfaceC24303i2.release();
        this.f21087a0 = null;
        this.f21086Z = 0;
        m8617C();
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j
    public final void render(long j10, long j11) throws C1889e {
        boolean z10;
        C2209b0 c2209b0;
        boolean z11;
        long eventTime;
        int i10 = 2;
        int i11 = 1;
        if (this.f32110H) {
            long j12 = this.f21099m0;
            if (j12 != C16311C.TIME_UNSET && j10 >= j12) {
                m8618D();
                this.f21096j0 = true;
            }
        }
        if (this.f21096j0) {
            return;
        }
        C25739r c25739r = this.f21097k0;
        c25739r.getClass();
        boolean zEquals = Objects.equals(c25739r.f88847o, "application/x-media3-cues");
        C9200c.b bVar = this.f21093g0;
        Handler handler = this.f21092f0;
        boolean zMo1528c = false;
        zMo1528c = false;
        zMo1528c = false;
        C2209b0 c2209b1 = this.f21094h0;
        if (zEquals) {
            this.f21083W.getClass();
            if (!this.f21095i0) {
                C1890f c1890f = this.f21082V;
                if (m12837y(c2209b1, c1890f, 0) == -4) {
                    if (c1890f.m3177e(4)) {
                        this.f21095i0 = true;
                    } else {
                        c1890f.m3183p();
                        ByteBuffer byteBuffer = c1890f.f6118d;
                        byteBuffer.getClass();
                        long j13 = c1890f.f6120f;
                        byte[] bArrArray = byteBuffer.array();
                        int iArrayOffset = byteBuffer.arrayOffset();
                        int iLimit = byteBuffer.limit();
                        this.f21081U.getClass();
                        Parcel parcelObtain = Parcel.obtain();
                        parcelObtain.unmarshall(bArrArray, iArrayOffset, iLimit);
                        parcelObtain.setDataPosition(0);
                        Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
                        parcelObtain.recycle();
                        ArrayList parcelableArrayList = bundle.getParcelableArrayList("c");
                        parcelableArrayList.getClass();
                        AbstractC6765E.b bVar2 = AbstractC6765E.f22962b;
                        AbstractC6765E.a aVar = new AbstractC6765E.a();
                        for (int i12 = 0; i12 < parcelableArrayList.size(); i12++) {
                            Bundle bundle2 = (Bundle) parcelableArrayList.get(i12);
                            bundle2.getClass();
                            aVar.m9111c(C0229a.m474b(bundle2));
                        }
                        C24297c c24297c = new C24297c(aVar.m9128g(), j13, bundle.getLong("d"));
                        c1890f.mo3180g();
                        zMo1528c = this.f21083W.mo1528c(c24297c, j10);
                    }
                }
            }
            long jMo1529d = this.f21083W.mo1529d(this.f21098l0);
            if (jMo1529d == Long.MIN_VALUE && this.f21095i0 && !zMo1528c) {
                this.f21096j0 = true;
            }
            if (jMo1529d != Long.MIN_VALUE && jMo1529d <= j10) {
                zMo1528c = true;
            }
            if (zMo1528c) {
                AbstractC6765E<C0229a> abstractC6765EMo1526a = this.f21083W.mo1526a(j10);
                long jMo1527b = this.f21083W.mo1527b(j10);
                C0231c c0231c = new C0231c(m8616B(jMo1527b), abstractC6765EMo1526a);
                if (handler != null) {
                    handler.obtainMessage(1, c0231c).sendToTarget();
                } else {
                    C9200c.this.f32202m.m1055f(27, new C0476b(c0231c.f853a, i10));
                    C9200c c9200c = C9200c.this;
                    c9200c.f32185d0 = c0231c;
                    c9200c.f32202m.m1055f(27, new C1517M(c0231c, i11));
                }
                this.f21083W.mo1530e(jMo1527b);
            }
            this.f21098l0 = j10;
            return;
        }
        m8619z();
        this.f21098l0 = j10;
        if (this.f21090d0 == null) {
            InterfaceC24303i interfaceC24303i = this.f21087a0;
            interfaceC24303i.getClass();
            interfaceC24303i.setPositionUs(j10);
            try {
                InterfaceC24303i interfaceC24303i2 = this.f21087a0;
                interfaceC24303i2.getClass();
                this.f21090d0 = interfaceC24303i2.dequeueOutputBuffer();
            } catch (C24304j e10) {
                C0550x.m1060e("Subtitle decoding failed. streamFormat=" + this.f21097k0, e10);
                C0231c c0231c2 = new C0231c(m8616B(this.f21098l0), C6809l0.f23112e);
                if (handler != null) {
                    handler.obtainMessage(1, c0231c2).sendToTarget();
                } else {
                    C9200c.this.f32202m.m1055f(27, new C0476b(c0231c2.f853a, i10));
                    C9200c c9200c2 = C9200c.this;
                    c9200c2.f32185d0 = c0231c2;
                    c9200c2.f32202m.m1055f(27, new C1517M(c0231c2, i11));
                }
                m8618D();
                InterfaceC24303i interfaceC24303i3 = this.f21087a0;
                interfaceC24303i3.getClass();
                interfaceC24303i3.release();
                this.f21087a0 = null;
                this.f21086Z = 0;
                m8617C();
                return;
            }
        }
        if (this.f32122h != 2) {
            return;
        }
        if (this.f21089c0 != null) {
            long jM8615A = m8615A();
            z10 = false;
            while (jM8615A <= j10) {
                this.f21091e0++;
                jM8615A = m8615A();
                z10 = true;
            }
        } else {
            z10 = false;
        }
        AbstractC24307m abstractC24307m = this.f21090d0;
        if (abstractC24307m == null) {
            c2209b0 = c2209b1;
            z11 = z10;
        } else if (abstractC24307m.m3177e(4)) {
            if (!z10 && m8615A() == Long.MAX_VALUE) {
                if (this.f21086Z == 2) {
                    m8618D();
                    InterfaceC24303i interfaceC24303i4 = this.f21087a0;
                    interfaceC24303i4.getClass();
                    interfaceC24303i4.release();
                    this.f21087a0 = null;
                    this.f21086Z = 0;
                    m8617C();
                } else {
                    m8618D();
                    this.f21096j0 = true;
                }
            }
            c2209b0 = c2209b1;
            z11 = z10;
        } else {
            c2209b0 = c2209b1;
            z11 = z10;
            if (abstractC24307m.f6123b <= j10) {
                AbstractC24307m abstractC24307m2 = this.f21089c0;
                if (abstractC24307m2 != null) {
                    abstractC24307m2.mo3185n();
                }
                this.f21091e0 = abstractC24307m.getNextEventTimeIndex(j10);
                this.f21089c0 = abstractC24307m;
                this.f21090d0 = null;
                z11 = true;
            }
        }
        if (z11) {
            this.f21089c0.getClass();
            int nextEventTimeIndex = this.f21089c0.getNextEventTimeIndex(j10);
            if (nextEventTimeIndex == 0 || this.f21089c0.getEventTimeCount() == 0) {
                eventTime = this.f21089c0.f6123b;
            } else if (nextEventTimeIndex == -1) {
                AbstractC24307m abstractC24307m3 = this.f21089c0;
                eventTime = abstractC24307m3.getEventTime(abstractC24307m3.getEventTimeCount() - 1);
            } else {
                eventTime = this.f21089c0.getEventTime(nextEventTimeIndex - 1);
            }
            C0231c c0231c3 = new C0231c(m8616B(eventTime), this.f21089c0.getCues(j10));
            if (handler != null) {
                handler.obtainMessage(1, c0231c3).sendToTarget();
            } else {
                C9200c.this.f32202m.m1055f(27, new C0476b(c0231c3.f853a, i10));
                C9200c c9200c3 = C9200c.this;
                c9200c3.f32185d0 = c0231c3;
                c9200c3.f32202m.m1055f(27, new C1517M(c0231c3, i11));
            }
        }
        if (this.f21086Z == 2) {
            return;
        }
        while (!this.f21095i0) {
            try {
                C24306l c24306lDequeueInputBuffer = this.f21088b0;
                if (c24306lDequeueInputBuffer == null) {
                    InterfaceC24303i interfaceC24303i5 = this.f21087a0;
                    interfaceC24303i5.getClass();
                    c24306lDequeueInputBuffer = interfaceC24303i5.dequeueInputBuffer();
                    if (c24306lDequeueInputBuffer == null) {
                        return;
                    } else {
                        this.f21088b0 = c24306lDequeueInputBuffer;
                    }
                }
                if (this.f21086Z == 1) {
                    c24306lDequeueInputBuffer.f6103a = 4;
                    InterfaceC24303i interfaceC24303i6 = this.f21087a0;
                    interfaceC24303i6.getClass();
                    interfaceC24303i6.mo3179b(c24306lDequeueInputBuffer);
                    this.f21088b0 = null;
                    this.f21086Z = 2;
                    return;
                }
                int iM12837y = m12837y(c2209b0, c24306lDequeueInputBuffer, 0);
                if (iM12837y == -4) {
                    if (c24306lDequeueInputBuffer.m3177e(4)) {
                        this.f21095i0 = true;
                        this.f21085Y = false;
                    } else {
                        C25739r c25739r2 = (C25739r) c2209b0.f7086b;
                        if (c25739r2 == null) {
                            return;
                        }
                        c24306lDequeueInputBuffer.f82057j = c25739r2.f88852t;
                        c24306lDequeueInputBuffer.m3183p();
                        this.f21085Y &= !c24306lDequeueInputBuffer.m3177e(1);
                    }
                    if (!this.f21085Y) {
                        InterfaceC24303i interfaceC24303i7 = this.f21087a0;
                        interfaceC24303i7.getClass();
                        interfaceC24303i7.mo3179b(c24306lDequeueInputBuffer);
                        this.f21088b0 = null;
                    }
                } else if (iM12837y == -3) {
                    return;
                }
            } catch (C24304j e11) {
                C0550x.m1060e("Subtitle decoding failed. streamFormat=" + this.f21097k0, e11);
                C0231c c0231c4 = new C0231c(m8616B(this.f21098l0), C6809l0.f23112e);
                if (handler != null) {
                    handler.obtainMessage(1, c0231c4).sendToTarget();
                } else {
                    C9200c.this.f32202m.m1055f(27, new C0476b(c0231c4.f853a, i10));
                    C9200c c9200c4 = C9200c.this;
                    c9200c4.f32185d0 = c0231c4;
                    c9200c4.f32202m.m1055f(27, new C1517M(c0231c4, i11));
                }
                m8618D();
                InterfaceC24303i interfaceC24303i8 = this.f21087a0;
                interfaceC24303i8.getClass();
                interfaceC24303i8.release();
                this.f21087a0 = null;
                this.f21086Z = 0;
                m8617C();
                return;
            }
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC9198a
    /* JADX INFO: renamed from: w */
    public final void mo5815w(C25739r[] c25739rArr, long j10, long j11, InterfaceC4999v.b bVar) {
        C25739r c25739r = c25739rArr[0];
        this.f21097k0 = c25739r;
        if (Objects.equals(c25739r.f88847o, "application/x-media3-cues")) {
            this.f21083W = this.f21097k0.f88822M == 1 ? new C6279c() : new C0865i();
            return;
        }
        m8619z();
        if (this.f21087a0 != null) {
            this.f21086Z = 1;
        } else {
            m8617C();
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m8619z() {
        boolean z10 = Objects.equals(this.f21097k0.f88847o, MimeTypes.APPLICATION_CEA608) || Objects.equals(this.f21097k0.f88847o, MimeTypes.APPLICATION_MP4CEA608) || Objects.equals(this.f21097k0.f88847o, MimeTypes.APPLICATION_CEA708);
        String str = this.f21097k0.f88847o;
        if (!z10) {
            throw new IllegalStateException(C0354c.m567k("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
        }
    }
}
