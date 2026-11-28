package com.apple.mediaservices.amskit.fairplay;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p150H.C1787a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u0005J\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;", "", "getAppIntegrityToken", "Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider$AppIntegrityData;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AppIntegrityData", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface IExternalAppIntegrityProvider {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider$AppIntegrityData;", "", "appIntegrityToken", "", "integrityApiContextString", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAppIntegrityToken", "()Ljava/lang/String;", "getIntegrityApiContextString", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class AppIntegrityData {
        private final String appIntegrityToken;
        private final String integrityApiContextString;

        public AppIntegrityData(String appIntegrityToken, String integrityApiContextString) {
            C19981l.m26525g(appIntegrityToken, "appIntegrityToken");
            C19981l.m26525g(integrityApiContextString, "integrityApiContextString");
            this.appIntegrityToken = appIntegrityToken;
            this.integrityApiContextString = integrityApiContextString;
        }

        public static /* synthetic */ AppIntegrityData copy$default(AppIntegrityData appIntegrityData, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = appIntegrityData.appIntegrityToken;
            }
            if ((i10 & 2) != 0) {
                str2 = appIntegrityData.integrityApiContextString;
            }
            return appIntegrityData.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAppIntegrityToken() {
            return this.appIntegrityToken;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getIntegrityApiContextString() {
            return this.integrityApiContextString;
        }

        public final AppIntegrityData copy(String appIntegrityToken, String integrityApiContextString) {
            C19981l.m26525g(appIntegrityToken, "appIntegrityToken");
            C19981l.m26525g(integrityApiContextString, "integrityApiContextString");
            return new AppIntegrityData(appIntegrityToken, integrityApiContextString);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AppIntegrityData)) {
                return false;
            }
            AppIntegrityData appIntegrityData = (AppIntegrityData) other;
            return C19981l.m26521c(this.appIntegrityToken, appIntegrityData.appIntegrityToken) && C19981l.m26521c(this.integrityApiContextString, appIntegrityData.integrityApiContextString);
        }

        public final String getAppIntegrityToken() {
            return this.appIntegrityToken;
        }

        public final String getIntegrityApiContextString() {
            return this.integrityApiContextString;
        }

        public int hashCode() {
            return this.integrityApiContextString.hashCode() + (this.appIntegrityToken.hashCode() * 31);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("AppIntegrityData(appIntegrityToken=");
            sb2.append(this.appIntegrityToken);
            sb2.append(", integrityApiContextString=");
            return C1787a.m3020f(sb2, this.integrityApiContextString, ')');
        }
    }

    Object getAppIntegrityToken(Continuation<? super AppIntegrityData> continuation) throws Exception;
}
