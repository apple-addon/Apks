package p242L9;

import android.content.Context;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.figarometrics.events.Event;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p282N8.InterfaceC3945q;

/* JADX INFO: renamed from: L9.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3483a extends Event {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: L9.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ a[] $VALUES;
        public static final a Authorization;
        public static final a Error;
        public static final a Verification;

        static {
            a aVar = new a("Authorization", 0);
            Authorization = aVar;
            a aVar2 = new a("Verification", 1);
            Verification = aVar2;
            a aVar3 = new a("Error", 2);
            Error = aVar3;
            $VALUES = new a[]{aVar, aVar2, aVar3};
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

    public C3483a(String str, ArrayList arrayList, int i10, String str2) {
        super(Event.EventType.dialog);
        try {
            this.eventData.put("dialogType", a.valueOf("alert").name());
        } catch (IllegalArgumentException unused) {
        }
        this.eventData.put("dialogId", str);
        if (str2 != null && !str2.isEmpty()) {
            this.eventData.put("details", str2);
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
        ArrayList arrayList2 = new ArrayList();
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            ((C11378b.d) arrayList.get(i11)).getClass();
            HashMap map = new HashMap();
            String str3 = "";
            map.put("targetId", "");
            if ("".equals(contextM15193a.getString(R.string.store_services_dialog_create_id))) {
                str3 = "navigate";
            } else if ("".equals(contextM15193a.getString(R.string.store_services_dialog_use_existing_id))) {
                str3 = "signIn";
            } else if ("".equals(contextM15193a.getString(R.string.cancel))) {
                str3 = "cancel";
            }
            map.put("actionType", str3);
            arrayList2.add(map);
        }
        this.eventData.put("userActions", arrayList2);
        this.eventData.put("actionType", (String) ((Map) arrayList2.get(i10)).get("actionType"));
        this.eventData.put("targetId", (String) ((Map) arrayList2.get(i10)).get("targetId"));
    }

    public C3483a(InterfaceC3945q interfaceC3945q, String str, String str2, String str3, String str4, String[] strArr, String str5, String str6, String str7, HashMap map) {
        super(Event.EventType.dialog, interfaceC3945q);
        if (str != null) {
            this.eventData.put("dialogId", str);
        }
        if (str2 != null) {
            this.eventData.put("dialogType", str2);
        }
        if (str3 != null) {
            this.eventData.put("title", str3);
        }
        if (str4 != null) {
            this.eventData.put("message", str4);
        }
        this.eventData.put("options", Arrays.asList(strArr));
        if (str5 != null) {
            this.eventData.put("targetId", str5);
        }
        if (str6 != null) {
            this.eventData.put("targetType", str6);
        }
        if (str7 != null) {
            this.eventData.put("actionType", str7);
        }
        if (map != null) {
            this.eventData.put("userActions", Collections.singletonList(map));
        }
    }
}
