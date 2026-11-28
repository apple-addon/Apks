package com.google.android.gms.internal.cast;

import com.google.android.exoplayer2.C16311C;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.k3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16792k3 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16792k3 zzaz;
    private InterfaceC16618P6 zzA;
    private InterfaceC16618P6 zzB;
    private C16695Z4 zzC;
    private int zzD;
    private int zzE;
    private C16551H3 zzF;
    private int zzG;
    private C16774i3 zzH;
    private InterfaceC16618P6 zzI;
    private C16551H3 zzJ;
    private int zzK;
    private int zzL;
    private int zzM;
    private int zzN;
    private int zzO;
    private int zzP;
    private C16928z5 zzQ;
    private C16720c3 zzR;
    private C16864s3 zzS;
    private C16622Q2 zzT;
    private C16766h4 zzU;
    private C16679X4 zzV;
    private C16820n4 zzW;
    private InterfaceC16618P6 zzX;
    private C16802l4 zzY;
    private int zzZ;
    private C16919y4 zzaa;
    private InterfaceC16618P6 zzab;
    private boolean zzac;
    private boolean zzad;
    private int zzae;
    private C16637S2 zzaf;
    private C16544G4 zzag;
    private C16712b4 zzah;
    private C16503B3 zzai;
    private C16901w4 zzaj;
    private C16767h5 zzak;
    private C16511C3 zzal;
    private int zzam;
    private int zzan;
    private int zzao;
    private InterfaceC16618P6 zzap;
    private C16521D5 zzaq;
    private C16785j5 zzar;
    private C16749f5 zzas;
    private C16747f3 zzat;
    private C16848q5 zzau;
    private C16647T4 zzav;
    private C16784j4 zzaw;
    private C16662V3 zzax;
    private int zzb;
    private int zzd;
    private long zze;
    private long zzf;
    private int zzg;
    private C16678X3 zzh;
    private C16528E4 zzi;
    private C16623Q3 zzj;
    private C16591M3 zzk;
    private C16765h3 zzl;
    private C16512C4 zzm;
    private C16677X2 zzn;
    private C16884u5 zzo;
    private C16575K3 zzq;
    private C16549H1 zzr;
    private int zzu;
    private C16883u4 zzv;
    private InterfaceC16618P6 zzy;
    private InterfaceC16618P6 zzz;
    private byte zzay = 2;
    private String zzp = "";
    private String zzs = "";
    private String zzt = "";
    private String zzw = "";
    private InterfaceC16602N6 zzx = C16586L6.f54384e;

    static {
        C16792k3 c16792k3 = new C16792k3();
        zzaz = c16792k3;
        AbstractC16578K6.m20415j(C16792k3.class, c16792k3);
    }

    public C16792k3() {
        C16841p7 c16841p7 = C16841p7.f54684e;
        this.zzy = c16841p7;
        this.zzz = c16841p7;
        this.zzA = c16841p7;
        this.zzB = c16841p7;
        this.zzI = c16841p7;
        this.zzX = c16841p7;
        this.zzab = c16841p7;
        this.zzap = c16841p7;
    }

    /* JADX INFO: renamed from: q */
    public static C16783j3 m20577q() {
        return (C16783j3) zzaz.m20420f();
    }

    /* JADX INFO: renamed from: r */
    public static C16783j3 m20578r(C16792k3 c16792k3) {
        C16554H6 c16554h6M20420f = zzaz.m20420f();
        AbstractC16578K6 abstractC16578K6 = c16554h6M20420f.f54357a;
        if (!abstractC16578K6.equals(c16792k3)) {
            if (!c16554h6M20420f.f54358b.m20423m()) {
                AbstractC16578K6 abstractC16578K7 = (AbstractC16578K6) abstractC16578K6.mo20368l(4, null);
                C16832o7.f54673c.m20632a(abstractC16578K7.getClass()).mo20605c(abstractC16578K7, c16554h6M20420f.f54358b);
                c16554h6M20420f.f54358b = abstractC16578K7;
            }
            AbstractC16578K6 abstractC16578K8 = c16554h6M20420f.f54358b;
            C16832o7.f54673c.m20632a(abstractC16578K8.getClass()).mo20605c(abstractC16578K8, c16792k3);
        }
        return (C16783j3) c16554h6M20420f;
    }

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ void m20579A(C16864s3 c16864s3) {
        this.zzS = c16864s3;
        this.zzd |= 4;
    }

    /* JADX INFO: renamed from: B */
    public final void m20580B(C16693Z2 c16693z2) {
        InterfaceC16618P6 interfaceC16618P6 = this.zzX;
        if (!interfaceC16618P6.mo20451a()) {
            int size = interfaceC16618P6.size();
            this.zzX = interfaceC16618P6.mo20384m(size + size);
        }
        this.zzX.add(c16693z2);
    }

    /* JADX INFO: renamed from: C */
    public final /* synthetic */ void m20581C(C16637S2 c16637s2) {
        this.zzaf = c16637s2;
        this.zzd |= C16311C.ROLE_FLAG_EASY_TO_READ;
    }

    /* JADX INFO: renamed from: D */
    public final /* synthetic */ void m20582D(C16749f5 c16749f5) {
        this.zzas = c16749f5;
        this.zzd |= 33554432;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzay);
        }
        if (i11 == 2) {
            return new C16850q7(zzaz, "\u0001H\u0000\u0002\u0001HH\u0000\t\u0001\u0001ဂ\u0000\u0002ဂ\u0001\u0003᠌\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bဉ\u0007\tဈ\u000e\nဉ\b\u000bဉ\t\fဉ\n\rဈ\u000b\u000eဉ\f\u000fဉ\r\u0010ဉ\u0011\u0011ဈ\u0012\u0012\u0016\u0013\u001b\u0014\u001b\u0015\u001b\u0016\u001b\u0017᠌\u0014\u0018ဉ\u0018\u0019\u001b\u001aဉ\u0019\u001b᠌\u001b\u001cင\u001c\u001dင\u001d\u001eင\u001e\u001fဆ\u001f ဉ !ဉ!\"ဉ##᠌\u0015$ဉ\u0016%ᐉ$&ဉ%'ဉ&(\u001b)᠌(*ဉ)+\u001b,᠌\u001a-ဇ*.ဇ+/᠌,0ဉ-1င\u00172ဉ.3ဉ/4ဉ15ဉ26ဉ37᠌48᠌59᠌6:\u001b;ဈ\u000f<ဉ7=ဉ0>ဉ\u0013?ဉ\"@င\u0010Aဉ8Bဉ'Cဉ9Dဉ:Eဉ;Fဉ<Gဉ=Hဉ>", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", C16518D2.f54323a, "zzh", "zzi", "zzj", "zzk", "zzl", "zzs", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzv", "zzw", "zzx", "zzy", C16694Z3.class, "zzz", C16730d4.class, "zzA", C16527E3.class, "zzB", C16713b5.class, "zzD", C16899w2.f54797a, "zzH", "zzI", C16551H3.class, "zzJ", "zzL", C16710b2.f54526a, "zzM", "zzN", "zzO", "zzP", "zzQ", "zzR", "zzT", "zzE", C16881u2.f54767a, "zzF", "zzU", "zzV", "zzW", "zzX", C16693Z2.class, "zzZ", C16890v2.f54786a, "zzaa", "zzab", C16738e3.class, "zzK", C16701a2.f54495a, "zzac", "zzad", "zzae", C16684Y1.f54471a, "zzaf", "zzG", "zzag", "zzah", "zzaj", "zzak", "zzal", "zzam", C16597N1.f54396a, "zzan", C16809m2.f54647a, "zzao", C16589M1.f54387a, "zzap", C16866s5.class, "zzt", "zzaq", "zzai", "zzC", "zzS", "zzu", "zzar", "zzY", "zzas", "zzat", "zzau", "zzav", "zzaw", "zzax"});
        }
        if (i11 == 3) {
            return new C16792k3();
        }
        if (i11 == 4) {
            return new C16783j3(zzaz);
        }
        if (i11 == 5) {
            return zzaz;
        }
        this.zzay = abstractC16578K6 == null ? (byte) 0 : (byte) 1;
        return null;
    }

    /* JADX INFO: renamed from: p */
    public final C16720c3 m20583p() {
        C16720c3 c16720c3 = this.zzR;
        return c16720c3 == null ? C16720c3.m20504r() : c16720c3;
    }

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ void m20584s(long j10) {
        this.zzb |= 2;
        this.zzf = j10;
    }

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ void m20585t(String str) {
        str.getClass();
        this.zzb |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
        this.zzp = str;
    }

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ void m20586u(String str) {
        str.getClass();
        this.zzb |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
        this.zzs = str;
    }

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ void m20587v(String str) {
        str.getClass();
        this.zzb |= 32768;
        this.zzt = str;
    }

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ void m20588w(int i10) {
        this.zzb |= C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        this.zzu = i10;
    }

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ void m20589x(String str) {
        this.zzb |= 262144;
        this.zzw = str;
    }

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ void m20590y(int i10) {
        this.zzb |= Integer.MIN_VALUE;
        this.zzP = i10;
    }

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ void m20591z(C16720c3 c16720c3) {
        this.zzR = c16720c3;
        this.zzd |= 2;
    }
}
