package p580c9;

import bi.C10083v;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p149Gj.C1709B;

/* JADX INFO: renamed from: c9.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10162c {

    /* JADX INFO: renamed from: c9.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f37205a;

        static {
            int[] iArr = new int[ICloudMemberType.values().length];
            try {
                iArr[ICloudMemberType.TEEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ICloudMemberType.CHILD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f37205a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final String m14704a(ICloudFamilyMember iCloudFamilyMember, boolean z10) {
        C19981l.m26525g(iCloudFamilyMember, "<this>");
        if (z10) {
            String lastName = iCloudFamilyMember.getLastName();
            if (lastName == null) {
                lastName = "";
            }
            String firstName = iCloudFamilyMember.getFirstName();
            return lastName.concat(firstName != null ? firstName : "");
        }
        String firstName2 = iCloudFamilyMember.getFirstName();
        if (firstName2 == null) {
            firstName2 = "";
        }
        String lastName2 = iCloudFamilyMember.getLastName();
        return C1708A.m2880k0(firstName2 + " " + (lastName2 != null ? lastName2 : "")).toString();
    }

    /* JADX INFO: renamed from: b */
    public static final String m14705b(String str) {
        C19981l.m26525g(str, "<this>");
        List listM2871b0 = C1708A.m2871b0(str, new char[]{' ', '.', '@'});
        ArrayList arrayList = new ArrayList();
        Iterator it = listM2871b0.iterator();
        while (it.hasNext()) {
            Character chM2884o0 = C1709B.m2884o0((String) it.next());
            String string = chM2884o0 != null ? Character.valueOf(Character.toUpperCase(chM2884o0.charValue())).toString() : null;
            if (string != null) {
                arrayList.add(string);
            }
        }
        return C10083v.m14454j0(C10083v.m14420G0(arrayList, 2), "", null, null, null, 62);
    }
}
