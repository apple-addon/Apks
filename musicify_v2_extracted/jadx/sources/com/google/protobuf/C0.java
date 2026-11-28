package com.google.protobuf;

import com.google.protobuf.AbstractC4876a;
import com.google.protobuf.AbstractC4876a.AbstractC0645a;
import com.google.protobuf.InterfaceC4895j0;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0<MType extends AbstractC4876a, BType extends AbstractC4876a.AbstractC0645a, IType extends InterfaceC4895j0> implements AbstractC4876a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC4876a.b f55632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BType f55633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MType f55634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f55635d;

    public C0(MType mtype, AbstractC4876a.b bVar, boolean z10) {
        Charset charset = K.f55772a;
        mtype.getClass();
        this.f55634c = mtype;
        this.f55632a = bVar;
        this.f55635d = z10;
    }

    @Override // com.google.protobuf.AbstractC4876a.b
    public final void a() {
        h();
    }

    public final MType b() {
        this.f55635d = true;
        return (MType) e();
    }

    public final void c() {
        MType mtype = this.f55634c;
        this.f55634c = (MType) (mtype != null ? mtype.getDefaultInstanceForType() : this.f55633b.getDefaultInstanceForType());
        BType btype = this.f55633b;
        if (btype != null) {
            btype.dispose();
            this.f55633b = null;
        }
        h();
        this.f55635d = true;
    }

    public final BType d() {
        if (this.f55633b == null) {
            BType btype = (BType) this.f55634c.newBuilderForType(this);
            this.f55633b = btype;
            btype.mergeFrom(this.f55634c);
            this.f55633b.markClean();
        }
        return this.f55633b;
    }

    public final MType e() {
        if (this.f55634c == null) {
            this.f55634c = (MType) this.f55633b.buildPartial();
        }
        return this.f55634c;
    }

    public final IType f() {
        BType btype = this.f55633b;
        return btype != null ? btype : this.f55634c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000f  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void g(AbstractC4876a abstractC4876a) {
        if (this.f55633b == null) {
            InterfaceC4883d0 interfaceC4883d0 = this.f55634c;
            if (interfaceC4883d0 == interfaceC4883d0.getDefaultInstanceForType()) {
                this.f55634c = abstractC4876a;
            } else {
                d().mergeFrom((InterfaceC4883d0) abstractC4876a);
            }
        } else {
            d().mergeFrom((InterfaceC4883d0) abstractC4876a);
        }
        h();
    }

    public final void h() {
        AbstractC4876a.b bVar;
        if (this.f55633b != null) {
            this.f55634c = null;
        }
        if (!this.f55635d || (bVar = this.f55632a) == null) {
            return;
        }
        bVar.a();
        this.f55635d = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i(AbstractC4876a abstractC4876a) {
        Charset charset = K.f55772a;
        abstractC4876a.getClass();
        this.f55634c = abstractC4876a;
        BType btype = this.f55633b;
        if (btype != null) {
            btype.dispose();
            this.f55633b = null;
        }
        h();
    }
}
