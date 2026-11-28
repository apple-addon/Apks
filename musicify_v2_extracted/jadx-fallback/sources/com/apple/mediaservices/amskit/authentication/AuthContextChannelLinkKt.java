package com.apple.mediaservices.amskit.authentication;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"fromChannelLink", "Lcom/apple/mediaservices/amskit/authentication/AuthContext;", "Lcom/apple/mediaservices/amskit/authentication/AuthContext$Companion;", "linkParams", "", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AuthContextChannelLinkKt {
    public static final com.apple.mediaservices.amskit.authentication.AuthContext fromChannelLink(com.apple.mediaservices.amskit.authentication.AuthContext.Companion r1, java.lang.String r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r1 = "linkParams"
            kotlin.jvm.internal.l.g(r2, r1)
            com.apple.mediaservices.amskit.authentication.AuthContext r1 = new com.apple.mediaservices.amskit.authentication.AuthContext
            com.apple.mediaservices.amskit.bindings.AuthContext r2 = com.apple.mediaservices.amskit.bindings.AuthContext.fromChannelLink(r2)
            java.lang.String r0 = "fromChannelLink(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            r1.<init>(r2)
            return r1
    }
}
