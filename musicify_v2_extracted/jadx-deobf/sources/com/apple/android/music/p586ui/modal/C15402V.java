package com.apple.android.music.p586ui.modal;

import bi.C10085x;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p389Sb.C5831B1;
import p449Vb.C7110O;
import p679hi.InterfaceC18961a;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15402V extends C15412a {

    /* JADX INFO: renamed from: d */
    public final List<b> f52172d;

    /* JADX INFO: renamed from: e */
    public final a f52173e;

    /* JADX INFO: renamed from: f */
    public final boolean f52174f;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.ui.modal.V$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a HORIZONTAL;
        public static final a VERTICAL;

        static {
            a aVar = new a("HORIZONTAL", 0);
            HORIZONTAL = aVar;
            a aVar2 = new a("VERTICAL", 1);
            VERTICAL = aVar2;
            a[] aVarArr = {aVar, aVar2};
            $VALUES = aVarArr;
            $ENTRIES = C17167h0.m21477e(aVarArr);
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    public C15402V() {
        this(null, null, null, null, 63);
    }

    public C15402V(String str, String str2, List list, a layout, int i10) {
        str = (i10 & 1) != 0 ? null : str;
        str2 = (i10 & 2) != 0 ? null : str2;
        list = (i10 & 4) != 0 ? C10085x.f36819a : list;
        layout = (i10 & 8) != 0 ? a.HORIZONTAL : layout;
        boolean z10 = (i10 & 16) == 0;
        C5831B1 c5831b1 = new C5831B1(3);
        C19981l.m26525g(layout, "layout");
        super(str, str2, c5831b1);
        this.f52172d = list;
        this.f52173e = layout;
        this.f52174f = z10;
    }

    /* JADX INFO: renamed from: com.apple.android.music.ui.modal.V$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final String f52175a;

        /* JADX INFO: renamed from: b */
        public final boolean f52176b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC21222a<Unit> f52177c;

        public b(String str, boolean z10, InterfaceC21222a<Unit> onClick) {
            C19981l.m26525g(onClick, "onClick");
            this.f52175a = str;
            this.f52176b = z10;
            this.f52177c = onClick;
        }

        public /* synthetic */ b(String str, InterfaceC21222a interfaceC21222a, int i10) {
            this(str, false, (InterfaceC21222a<Unit>) ((i10 & 4) != 0 ? new C7110O(4) : interfaceC21222a));
        }
    }
}
