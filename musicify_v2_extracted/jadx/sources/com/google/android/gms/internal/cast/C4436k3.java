package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.k3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4436k3 extends K6 implements j7 {
    private static final C4436k3 zzaz;
    private P6 zzA;
    private P6 zzB;
    private Z4 zzC;
    private int zzD;
    private int zzE;
    private H3 zzF;
    private int zzG;
    private C4420i3 zzH;
    private P6 zzI;
    private H3 zzJ;
    private int zzK;
    private int zzL;
    private int zzM;
    private int zzN;
    private int zzO;
    private int zzP;
    private C4557z5 zzQ;
    private C4372c3 zzR;
    private C4499s3 zzS;
    private Q2 zzT;
    private C4413h4 zzU;
    private X4 zzV;
    private C4461n4 zzW;
    private P6 zzX;
    private C4445l4 zzY;
    private int zzZ;
    private C4548y4 zzaa;
    private P6 zzab;
    private boolean zzac;
    private boolean zzad;
    private int zzae;
    private S2 zzaf;
    private G4 zzag;
    private C4365b4 zzah;
    private B3 zzai;
    private C4532w4 zzaj;
    private C4414h5 zzak;
    private C3 zzal;
    private int zzam;
    private int zzan;
    private int zzao;
    private P6 zzap;
    private D5 zzaq;
    private C4430j5 zzar;
    private C4398f5 zzas;
    private C4396f3 zzat;
    private C4486q5 zzau;
    private T4 zzav;
    private C4429j4 zzaw;
    private V3 zzax;
    private int zzb;
    private int zzd;
    private long zze;
    private long zzf;
    private int zzg;
    private X3 zzh;
    private E4 zzi;
    private Q3 zzj;
    private M3 zzk;
    private C4412h3 zzl;
    private C4 zzm;
    private X2 zzn;
    private C4517u5 zzo;
    private K3 zzq;
    private H1 zzr;
    private int zzu;
    private C4516u4 zzv;
    private P6 zzy;
    private P6 zzz;
    private byte zzay = 2;
    private String zzp = "";
    private String zzs = "";
    private String zzt = "";
    private String zzw = "";
    private N6 zzx = L6.f52948e;

    static {
        C4436k3 c4436k3 = new C4436k3();
        zzaz = c4436k3;
        K6.j(C4436k3.class, c4436k3);
    }

    public C4436k3() {
        p7 p7Var = p7.f53245e;
        this.zzy = p7Var;
        this.zzz = p7Var;
        this.zzA = p7Var;
        this.zzB = p7Var;
        this.zzI = p7Var;
        this.zzX = p7Var;
        this.zzab = p7Var;
        this.zzap = p7Var;
    }

    public static C4428j3 q() {
        return (C4428j3) zzaz.f();
    }

    public static C4428j3 r(C4436k3 c4436k3) {
        H6 h6F = zzaz.f();
        K6 k10 = h6F.f52921a;
        if (!k10.equals(c4436k3)) {
            if (!h6F.f52922b.m()) {
                K6 k11 = (K6) k10.l(4, null);
                o7.f53234c.a(k11.getClass()).c(k11, h6F.f52922b);
                h6F.f52922b = k11;
            }
            K6 k12 = h6F.f52922b;
            o7.f53234c.a(k12.getClass()).c(k12, c4436k3);
        }
        return (C4428j3) h6F;
    }

    public final /* synthetic */ void A(C4499s3 c4499s3) {
        this.zzS = c4499s3;
        this.zzd |= 4;
    }

    public final void B(Z2 z10) {
        P6 p8 = this.zzX;
        if (!p8.a()) {
            int size = p8.size();
            this.zzX = p8.m(size + size);
        }
        this.zzX.add(z10);
    }

    public final /* synthetic */ void C(S2 s10) {
        this.zzaf = s10;
        this.zzd |= com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
    }

    public final /* synthetic */ void D(C4398f5 c4398f5) {
        this.zzas = c4398f5;
        this.zzd |= 33554432;
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzay);
        }
        if (i11 == 2) {
            return new q7(zzaz, "\u0001H\u0000\u0002\u0001HH\u0000\t\u0001\u0001ဂ\u0000\u0002ဂ\u0001\u0003᠌\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bဉ\u0007\tဈ\u000e\nဉ\b\u000bဉ\t\fဉ\n\rဈ\u000b\u000eဉ\f\u000fဉ\r\u0010ဉ\u0011\u0011ဈ\u0012\u0012\u0016\u0013\u001b\u0014\u001b\u0015\u001b\u0016\u001b\u0017᠌\u0014\u0018ဉ\u0018\u0019\u001b\u001aဉ\u0019\u001b᠌\u001b\u001cင\u001c\u001dင\u001d\u001eင\u001e\u001fဆ\u001f ဉ !ဉ!\"ဉ##᠌\u0015$ဉ\u0016%ᐉ$&ဉ%'ဉ&(\u001b)᠌(*ဉ)+\u001b,᠌\u001a-ဇ*.ဇ+/᠌,0ဉ-1င\u00172ဉ.3ဉ/4ဉ15ဉ26ဉ37᠌48᠌59᠌6:\u001b;ဈ\u000f<ဉ7=ဉ0>ဉ\u0013?ဉ\"@င\u0010Aဉ8Bဉ'Cဉ9Dဉ:Eဉ;Fဉ<Gဉ=Hဉ>", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", D2.f52887a, "zzh", "zzi", "zzj", "zzk", "zzl", "zzs", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzv", "zzw", "zzx", "zzy", Z3.class, "zzz", C4381d4.class, "zzA", E3.class, "zzB", C4366b5.class, "zzD", C4530w2.f53356a, "zzH", "zzI", H3.class, "zzJ", "zzL", C4363b2.f53087a, "zzM", "zzN", "zzO", "zzP", "zzQ", "zzR", "zzT", "zzE", C4514u2.f53326a, "zzF", "zzU", "zzV", "zzW", "zzX", Z2.class, "zzZ", C4522v2.f53345a, "zzaa", "zzab", C4388e3.class, "zzK", C4355a2.f53058a, "zzac", "zzad", "zzae", Y1.f53035a, "zzaf", "zzG", "zzag", "zzah", "zzaj", "zzak", "zzal", "zzam", N1.f52960a, "zzan", C4451m2.f53208a, "zzao", M1.f52951a, "zzap", C4501s5.class, "zzt", "zzaq", "zzai", "zzC", "zzS", "zzu", "zzar", "zzY", "zzas", "zzat", "zzau", "zzav", "zzaw", "zzax"});
        }
        if (i11 == 3) {
            return new C4436k3();
        }
        if (i11 == 4) {
            return new C4428j3(zzaz);
        }
        if (i11 == 5) {
            return zzaz;
        }
        this.zzay = k10 == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final C4372c3 p() {
        C4372c3 c4372c3 = this.zzR;
        return c4372c3 == null ? C4372c3.r() : c4372c3;
    }

    public final /* synthetic */ void s(long j10) {
        this.zzb |= 2;
        this.zzf = j10;
    }

    public final /* synthetic */ void t(String str) {
        str.getClass();
        this.zzb |= com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
        this.zzp = str;
    }

    public final /* synthetic */ void u(String str) {
        str.getClass();
        this.zzb |= com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
        this.zzs = str;
    }

    public final /* synthetic */ void v(String str) {
        str.getClass();
        this.zzb |= 32768;
        this.zzt = str;
    }

    public final /* synthetic */ void w(int i10) {
        this.zzb |= com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        this.zzu = i10;
    }

    public final /* synthetic */ void x(String str) {
        this.zzb |= 262144;
        this.zzw = str;
    }

    public final /* synthetic */ void y(int i10) {
        this.zzb |= Integer.MIN_VALUE;
        this.zzP = i10;
    }

    public final /* synthetic */ void z(C4372c3 c4372c3) {
        this.zzR = c4372c3;
        this.zzd |= 2;
    }
}
