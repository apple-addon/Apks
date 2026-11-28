package p952xb;

import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.android.gms.internal.measurement.C17167h0;
import gi.AbstractC18775c;
import java.util.List;
import p679hi.InterfaceC18961a;

/* JADX INFO: renamed from: xb.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC25084d {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: xb.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a Failure;
        public static final a ReExecute;
        public static final a Success;

        static {
            a aVar = new a("Success", 0);
            Success = aVar;
            a aVar2 = new a("ReExecute", 1);
            ReExecute = aVar2;
            a aVar3 = new a("Failure", 2);
            Failure = aVar3;
            a[] aVarArr = {aVar, aVar2, aVar3};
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

    /* JADX INFO: renamed from: xb.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {
        /* JADX INFO: renamed from: a */
        public abstract List<InterfaceC25084d> mo19215a(Response response);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: xb.d$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;
        public static final c Anisette;
        public static final c AskPermission;
        public static final c Authenticate;
        public static final c CreateAccount;
        public static final c DelayedGoto;
        public static final c DeviceLinkCreateAccount;
        public static final c FpdiExpiredSession;
        public static final c GoTo;
        public static final c GoToButton;
        public static final c InvalidateURLBags;
        public static final c OpenCommerceURL;
        public static final c OpenURL;
        public static final c PingURL;
        public static final c Purchase;
        public static final c Redeem;
        public static final c Reset;
        public static final c SetCookies;
        public static final c SetStoreFront;
        public static final c SetXToken;
        public static final c ShowDialog;
        public static final c Unknown;

        static {
            c cVar = new c("Anisette", 0);
            Anisette = cVar;
            c cVar2 = new c("AskPermission", 1);
            AskPermission = cVar2;
            c cVar3 = new c("Authenticate", 2);
            Authenticate = cVar3;
            c cVar4 = new c("CreateAccount", 3);
            CreateAccount = cVar4;
            c cVar5 = new c("DeviceLinkCreateAccount", 4);
            DeviceLinkCreateAccount = cVar5;
            c cVar6 = new c("GoTo", 5);
            GoTo = cVar6;
            c cVar7 = new c("GoToButton", 6);
            GoToButton = cVar7;
            c cVar8 = new c("DelayedGoto", 7);
            DelayedGoto = cVar8;
            c cVar9 = new c("InvalidateURLBags", 8);
            InvalidateURLBags = cVar9;
            c cVar10 = new c("OpenURL", 9);
            OpenURL = cVar10;
            c cVar11 = new c("OpenCommerceURL", 10);
            OpenCommerceURL = cVar11;
            c cVar12 = new c("PingURL", 11);
            PingURL = cVar12;
            c cVar13 = new c("Redeem", 12);
            Redeem = cVar13;
            c cVar14 = new c("Reset", 13);
            Reset = cVar14;
            c cVar15 = new c("Purchase", 14);
            Purchase = cVar15;
            c cVar16 = new c("SetCookies", 15);
            SetCookies = cVar16;
            c cVar17 = new c("SetStoreFront", 16);
            SetStoreFront = cVar17;
            c cVar18 = new c("SetXToken", 17);
            SetXToken = cVar18;
            c cVar19 = new c("ShowDialog", 18);
            ShowDialog = cVar19;
            c cVar20 = new c("FpdiExpiredSession", 19);
            FpdiExpiredSession = cVar20;
            c cVar21 = new c("Unknown", 20);
            Unknown = cVar21;
            c[] cVarArr = {cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, cVar9, cVar10, cVar11, cVar12, cVar13, cVar14, cVar15, cVar16, cVar17, cVar18, cVar19, cVar20, cVar21};
            $VALUES = cVarArr;
            $ENTRIES = C17167h0.m21477e(cVarArr);
        }

        public c() {
            throw null;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: a */
    Object mo19214a(C25081a c25081a, AbstractC18775c abstractC18775c);

    c type();
}
