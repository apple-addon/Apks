package com.apple.android.music.collection.mediaapi.controller;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000î\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010#\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\b\u0007\u0018\u0000 \u0098\u00022\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0004\u0099\u0002\u009a\u0002B;\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0015J%\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010 \u001a\u00020\u00132\u0010\u0010\u001f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b0\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\"H\u0014¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\"H\u0014¢\u0006\u0004\b&\u0010%J+\u0010+\u001a\u00020\u00132\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010)\u001a\u00020\u00182\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b+\u0010,J!\u0010.\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010-\u001a\u00020\u0018H\u0016¢\u0006\u0004\b.\u0010/J!\u00100\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010-\u001a\u00020\u0018H\u0016¢\u0006\u0004\b0\u0010/J!\u00101\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010-\u001a\u00020\u0018H\u0016¢\u0006\u0004\b1\u0010/J!\u00102\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010-\u001a\u00020\u0018H\u0016¢\u0006\u0004\b2\u0010/J!\u00103\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010-\u001a\u00020\u0018H\u0016¢\u0006\u0004\b3\u0010/J\u0015\u00105\u001a\u00020\u00132\u0006\u00104\u001a\u00020\u0018¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\u0013¢\u0006\u0004\b7\u0010\u0015J\r\u00109\u001a\u000208¢\u0006\u0004\b9\u0010:J-\u0010A\u001a\u0004\u0018\u00010@2\u0006\u0010;\u001a\u0002082\b\b\u0002\u0010=\u001a\u00020<2\n\b\u0002\u0010?\u001a\u0004\u0018\u00010>¢\u0006\u0004\bA\u0010BJ%\u0010G\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020C2\u0006\u0010\u001a\u001a\u00020D2\u0006\u0010F\u001a\u00020E¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u000208H\u0016¢\u0006\u0004\bI\u0010:J1\u0010P\u001a\u00020N2\u0006\u0010K\u001a\u00020J2\u0006\u0010L\u001a\u00020\u00182\u0006\u0010M\u001a\u00020\u00182\n\b\u0002\u0010O\u001a\u0004\u0018\u00010N¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u000208H\u0002¢\u0006\u0004\bR\u0010:J!\u0010S\u001a\u0002082\u0010\u0010\u001f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b0\u001eH\u0002¢\u0006\u0004\bS\u0010TJ!\u0010U\u001a\u0002082\u0010\u0010\u001f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b0\u001eH\u0002¢\u0006\u0004\bU\u0010TJ!\u0010V\u001a\u0002082\u0010\u0010\u001f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b0\u001eH\u0002¢\u0006\u0004\bV\u0010TJ\u0019\u0010Y\u001a\u0004\u0018\u00010X2\u0006\u0010W\u001a\u00020'H\u0002¢\u0006\u0004\bY\u0010ZJ!\u0010\\\u001a\u00020\u00132\u0006\u0010W\u001a\u00020'2\b\u0010[\u001a\u0004\u0018\u00010EH\u0002¢\u0006\u0004\b\\\u0010]J+\u0010b\u001a\u00020\u00132\u0006\u0010_\u001a\u00020^2\b\u0010`\u001a\u0004\u0018\u00010E2\b\u0010a\u001a\u0004\u0018\u00010EH\u0002¢\u0006\u0004\bb\u0010cJ'\u0010d\u001a\u00020\u0013*\u00020^2\b\u0010`\u001a\u0004\u0018\u00010E2\b\u0010a\u001a\u0004\u0018\u00010EH\u0002¢\u0006\u0004\bd\u0010cJ5\u0010k\u001a\u0004\u0018\u00010E2\u0006\u0010f\u001a\u00020e2\b\u0010g\u001a\u0004\u0018\u00010E2\b\u0010i\u001a\u0004\u0018\u00010h2\u0006\u0010j\u001a\u000208H\u0002¢\u0006\u0004\bk\u0010lJ)\u0010n\u001a\u00020\u00132\u0006\u0010W\u001a\u00020'2\b\u0010m\u001a\u0004\u0018\u00010E2\u0006\u0010f\u001a\u00020eH\u0002¢\u0006\u0004\bn\u0010oJ'\u0010q\u001a\u0002082\u0006\u0010W\u001a\u00020'2\u0006\u0010m\u001a\u00020E2\u0006\u0010p\u001a\u00020eH\u0002¢\u0006\u0004\bq\u0010rJ\u000f\u0010s\u001a\u000208H\u0002¢\u0006\u0004\bs\u0010:J\u0017\u0010u\u001a\u0002082\u0006\u0010t\u001a\u00020\u0002H\u0002¢\u0006\u0004\bu\u0010vJ9\u0010z\u001a\"\u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010E\u0012\u0006\u0012\u0004\u0018\u00010E\u0012\u0006\u0012\u0004\u0018\u00010E0y\u0018\u00010\u001e2\b\u0010x\u001a\u0004\u0018\u00010wH\u0002¢\u0006\u0004\bz\u0010{J\u0011\u0010|\u001a\u0004\u0018\u00010EH\u0002¢\u0006\u0004\b|\u0010}J&\u0010\u0080\u0001\u001a\u00020\u00132\n\u0010~\u001a\u0006\u0012\u0002\b\u00030\u001b2\u0006\u0010\u007f\u001a\u00020>H\u0002¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0013\u0010\u0082\u0001\u001a\u0004\u0018\u00010EH\u0002¢\u0006\u0005\b\u0082\u0001\u0010}J'\u0010\u0084\u0001\u001a\u0006\u0012\u0002\b\u00030\u001b2\u0006\u0010\u001a\u001a\u00020\u00022\u0007\u0010\u0083\u0001\u001a\u00020\u0018H\u0002¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u0019\u0010\u0086\u0001\u001a\u0002082\u0006\u0010\u001a\u001a\u00020\u0002H\u0002¢\u0006\u0005\b\u0086\u0001\u0010vJ\u0011\u0010\u0087\u0001\u001a\u000208H\u0002¢\u0006\u0005\b\u0087\u0001\u0010:J\u0011\u0010\u0088\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b\u0088\u0001\u0010\u0015J\u0011\u0010\u0089\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b\u0089\u0001\u0010\u0015J\u0011\u0010\u008a\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b\u008a\u0001\u0010\u0015J\u0012\u0010\u008b\u0001\u001a\u00020<H\u0002¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u001b\u0010\u008e\u0001\u001a\u00020\u00132\u0007\u0010K\u001a\u00030\u008d\u0001H\u0002¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J5\u0010\u0091\u0001\u001a\u00020\u00132\u0010\u0010\u001f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b0\u001e2\u0006\u0010W\u001a\u00020'2\u0007\u0010\u0090\u0001\u001a\u000208H\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J5\u0010\u0096\u0001\u001a\u00020\u00132\u0007\u0010\u0093\u0001\u001a\u00020E2\u0006\u0010K\u001a\u00020w2\u0006\u0010W\u001a\u00020'2\b\u0010\u0095\u0001\u001a\u00030\u0094\u0001H\u0002¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u001a\u0010\u0098\u0001\u001a\u0002082\u0006\u0010K\u001a\u00020wH\u0002¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J#\u0010\u009a\u0001\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010-\u001a\u00020\u0018H\u0002¢\u0006\u0005\b\u009a\u0001\u0010/J\u001c\u0010\u009b\u0001\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J#\u0010\u009e\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u009d\u00012\u0006\u0010\u001a\u001a\u00020\u0002H\u0002¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\u001a\u0010 \u0001\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0002H\u0002¢\u0006\u0006\b \u0001\u0010\u009c\u0001J\u0019\u0010¡\u0001\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\u0018H\u0002¢\u0006\u0005\b¡\u0001\u00106J\u0011\u0010¢\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b¢\u0001\u0010\u0015J-\u0010¤\u0001\u001a\u00020@2\u0006\u0010;\u001a\u0002082\u0007\u0010\u007f\u001a\u00030£\u00012\b\b\u0002\u0010=\u001a\u00020<H\u0002¢\u0006\u0006\b¤\u0001\u0010¥\u0001J/\u0010§\u0001\u001a\u0004\u0018\u00010@2\u0006\u0010;\u001a\u0002082\u0007\u0010\u007f\u001a\u00030¦\u00012\b\b\u0002\u0010=\u001a\u00020<H\u0002¢\u0006\u0006\b§\u0001\u0010¨\u0001J$\u0010«\u0001\u001a\u00020\u00132\u0007\u0010K\u001a\u00030©\u00012\u0007\u0010ª\u0001\u001a\u000208H\u0002¢\u0006\u0006\b«\u0001\u0010¬\u0001J$\u0010\u00ad\u0001\u001a\u00020\u00132\u0007\u0010K\u001a\u00030©\u00012\u0007\u0010ª\u0001\u001a\u000208H\u0002¢\u0006\u0006\b\u00ad\u0001\u0010¬\u0001J(\u0010°\u0001\u001a\u00020\u00132\u0006\u0010W\u001a\u00020'2\f\b\u0002\u0010¯\u0001\u001a\u0005\u0018\u00010®\u0001H\u0002¢\u0006\u0006\b°\u0001\u0010±\u0001J\u001c\u0010´\u0001\u001a\u00030³\u00012\u0007\u0010²\u0001\u001a\u000208H\u0002¢\u0006\u0006\b´\u0001\u0010µ\u0001J\u0011\u0010¶\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b¶\u0001\u0010\u0015J/\u0010º\u0001\u001a\u00020\u00132\b\u0010·\u0001\u001a\u00030\u008d\u00012\b\u0010¸\u0001\u001a\u00030\u008d\u00012\u0007\u0010¹\u0001\u001a\u000208H\u0002¢\u0006\u0006\bº\u0001\u0010»\u0001J/\u0010½\u0001\u001a\u00030¼\u00012\b\u0010·\u0001\u001a\u00030\u008d\u00012\b\u0010¸\u0001\u001a\u00030\u008d\u00012\u0006\u0010;\u001a\u000208H\u0002¢\u0006\u0006\b½\u0001\u0010¾\u0001J\u001d\u0010¿\u0001\u001a\u0004\u0018\u0001082\u0007\u0010\u0093\u0001\u001a\u00020EH\u0002¢\u0006\u0006\b¿\u0001\u0010À\u0001R\u0015\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0006\u0010Á\u0001R\u0015\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\b\u0010Â\u0001R\u0015\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\n\u0010Ã\u0001R\u001a\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\u000f\n\u0005\b\f\u0010Ä\u0001\u001a\u0006\bÅ\u0001\u0010Æ\u0001R\u0015\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000e\u0010Ç\u0001R\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0010\u0010È\u0001R\u0017\u0010É\u0001\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÉ\u0001\u0010Ê\u0001R\u0017\u0010Ë\u0001\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\bË\u0001\u0010Ê\u0001R\u0017\u0010Ì\u0001\u001a\u00020E8\u0002X\u0082D¢\u0006\b\n\u0006\bÌ\u0001\u0010Í\u0001R\u0018\u0010Ï\u0001\u001a\u00030Î\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÏ\u0001\u0010Ð\u0001R)\u0010W\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bW\u0010Ñ\u0001\u001a\u0006\bÒ\u0001\u0010Ó\u0001\"\u0006\bÔ\u0001\u0010Õ\u0001R,\u0010×\u0001\u001a\u0005\u0018\u00010Ö\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b×\u0001\u0010Ø\u0001\u001a\u0006\bÙ\u0001\u0010Ú\u0001\"\u0006\bÛ\u0001\u0010Ü\u0001R0\u0010Ý\u0001\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001e8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bÝ\u0001\u0010Þ\u0001\u001a\u0006\bß\u0001\u0010à\u0001\"\u0005\bá\u0001\u0010!R\u001b\u0010â\u0001\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bâ\u0001\u0010ã\u0001R(\u0010¹\u0001\u001a\u0002088\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b¹\u0001\u0010ä\u0001\u001a\u0005\b¹\u0001\u0010:\"\u0006\bå\u0001\u0010æ\u0001R(\u0010ç\u0001\u001a\u0002088\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bç\u0001\u0010ä\u0001\u001a\u0005\bè\u0001\u0010:\"\u0006\bé\u0001\u0010æ\u0001R(\u0010ê\u0001\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bê\u0001\u0010Ê\u0001\u001a\u0006\bë\u0001\u0010ì\u0001\"\u0005\bí\u0001\u00106R(\u0010î\u0001\u001a\u0002088\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bî\u0001\u0010ä\u0001\u001a\u0005\bî\u0001\u0010:\"\u0006\bï\u0001\u0010æ\u0001R(\u0010ð\u0001\u001a\u0002088\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bð\u0001\u0010ä\u0001\u001a\u0005\bð\u0001\u0010:\"\u0006\bñ\u0001\u0010æ\u0001R(\u0010ò\u0001\u001a\u0002088\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bò\u0001\u0010ä\u0001\u001a\u0005\bò\u0001\u0010:\"\u0006\bó\u0001\u0010æ\u0001R\u0019\u0010ô\u0001\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bô\u0001\u0010ä\u0001R(\u0010ö\u0001\u001a\u0011\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u000208\u0018\u00010õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bö\u0001\u0010÷\u0001R%\u0010ú\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020E0ù\u00010ø\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bú\u0001\u0010û\u0001R\u0018\u0010ý\u0001\u001a\u00030ü\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bý\u0001\u0010þ\u0001R\u0018\u0010\u0080\u0002\u001a\u00030ÿ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0002\u0010\u0081\u0002R\u0019\u0010\u0082\u0002\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0002\u0010ä\u0001R\u001c\u0010\u0084\u0002\u001a\u0005\u0018\u00010\u0083\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0002\u0010\u0085\u0002R\u001b\u0010\u0086\u0002\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0002\u0010\u0087\u0002R\u001b\u0010\u0088\u0002\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0002\u0010\u0089\u0002R\u001c\u0010\u008b\u0002\u001a\u0005\u0018\u00010\u008a\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0002\u0010\u008c\u0002R\u0017\u0010\u008d\u0002\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0002\u0010Ê\u0001R\u0017\u0010\u008e\u0002\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0002\u0010Ê\u0001R\u0017\u0010\u008f\u0002\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0002\u0010Ê\u0001R\u0018\u0010\u0092\u0002\u001a\u00030\u008a\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0090\u0002\u0010\u0091\u0002R\u0016\u0010\u0093\u0002\u001a\u0002088BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0093\u0002\u0010:R\u0017\u0010\u0095\u0002\u001a\u00020\u00188BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0094\u0002\u0010ì\u0001R\u0018\u0010\u0097\u0002\u001a\u00030\u008a\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0096\u0002\u0010\u0091\u0002¨\u0006\u009f\u0002²\u0006\u000e\u0010\u009c\u0002\u001a\u00030\u009b\u00028\nX\u008a\u0084\u0002²\u0006,\u0010\u009e\u0002\u001a!\u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010E\u0012\u0006\u0012\u0004\u0018\u00010E\u0012\u0006\u0012\u0004\u0018\u00010E0y0\u009d\u00028\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u009c\u0002\u001a\u00030\u009b\u00028\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;", "Lcom/airbnb/epoxy/paging/PagedListEpoxyController;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "LHa/a;", "Lc8/j;", "Le/i;", "context", "Lo7/A;", "callbacks", "Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$b;", "addMusicCallback", "Lcom/apple/android/music/collection/mediaapi/controller/b;", "playlistPresenter", "Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;", "floatingElementsViewModel", "Landroid/os/Bundle;", "arguments", "<init>", "(Le/i;Lo7/A;Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$b;Lcom/apple/android/music/collection/mediaapi/controller/b;Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;Landroid/os/Bundle;)V", "", "pauseMotion", "()V", "restartMotion", "clearCachedHeader", "", "currentPosition", "item", "Lcom/airbnb/epoxy/w;", "buildItemModel", "(ILcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/airbnb/epoxy/w;", "", "models", "addModels", "(Ljava/util/List;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "Lcom/apple/android/music/mediaapi/models/Playlist;", "playlistCollection", "menuItemId", "launchMode", "onOptionSelectedToolbar", "(Lcom/apple/android/music/mediaapi/models/Playlist;ILjava/lang/Integer;)V", "position", "onAddToLibraryItemActionSwiped", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V", "onDownloadItemActionSwiped", "onDeleteFromLibraryItemActionSwiped", "onPlayNextItemActionSwiped", "onAddToQueueItemActionSwiped", "dy", "onDragOverScroll", "(I)V", "onDragOverScrollEnded", "", "isHeaderBound", "()Z", "isExpand", "", "animDuration", "Landroidx/databinding/ViewDataBinding;", "headerBinding", "Landroid/animation/Animator;", "animateHeader", "(ZJLandroidx/databinding/ViewDataBinding;)Landroid/animation/Animator;", "Landroid/content/Context;", "Lcom/apple/android/music/model/CollectionItemView;", "", "shareTitle", "shareItem", "(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;)V", "isBuildingModelsInProgress", "Landroid/view/ViewGroup;", "view", "width", "height", "Landroid/graphics/Bitmap;", "composeBitmap", "getBitmapFromLayoutWithComposeView", "(Landroid/view/ViewGroup;IILandroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "isPlaylistEditable", "shouldAddNoResultsModel", "(Ljava/util/List;)Z", "isEmptyFavoritePlaylist", "isEmptyItem", "playlist", "Lcom/airbnb/epoxy/l;", "addHeaderModel", "(Lcom/apple/android/music/mediaapi/models/Playlist;)Lcom/airbnb/epoxy/l;", "flavorArtworkToken", "loadUserPlaylistArtworkForTablet", "(Lcom/apple/android/music/mediaapi/models/Playlist;Ljava/lang/String;)V", "Landroid/view/TextureView;", "videoTexture", "videoAssetUrl", "playlistName", "startCatalogHeaderMotionIfNeeded", "(Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;)V", "createAndAssignMotionManager", "Lcom/apple/android/music/model/ArtworkVariantType;", "artworkTokenFlavor", "libraryArtworkToken", "Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;", "editorialVideo", "isMotionEnabled", "getMotionAssetUrl", "(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;Z)Ljava/lang/String;", "artworkToken", "populateNonUberArtwork", "(Lcom/apple/android/music/mediaapi/models/Playlist;Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V", "variant", "isArtworkCached", "(Lcom/apple/android/music/mediaapi/models/Playlist;Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)Z", "hasCollabData", "mediaEntity", "mediaEntityHasCollabAttributes", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "collabRelationship", "Lai/u;", "getProfileImageAttributes", "(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Ljava/util/List;", "getSubtitle", "()Ljava/lang/String;", "boundModel", "binding", "checkPendingRestoreHeader", "(Lcom/airbnb/epoxy/w;Landroidx/databinding/ViewDataBinding;)V", "getNotes", "pos", "addTrackModel", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)Lcom/airbnb/epoxy/w;", "isItemAvailable", "shouldShowTrackPosition", "addBottomLoadingModel", "showEmptyFavoritePlaylistMessage", "addNoSearchResultsModel", "getPlaylistDurationInMillis", "()J", "Landroid/view/View;", "centerViewInRemainingScreenSpace", "(Landroid/view/View;)V", "forceSquare", "addFooterModel", "(Ljava/util/List;Lcom/apple/android/music/mediaapi/models/Playlist;Z)V", "key", "Lm7/j;", "style", "addExtraSection", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lcom/apple/android/music/mediaapi/models/Playlist;Lm7/j;)V", "showSeeAll", "(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Z", "onSwipeItem", "getPlaylistItemIndex", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I", "", "getIndexesMapForItem", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/Set;", "getItemIndexWithFormerIds", "putBackSwipedItem", "postError", "Lq8/J3;", "animateNonUberHeader", "(ZLq8/J3;J)Landroid/animation/Animator;", "Lq8/M3;", "animateUberHeader", "(ZLq8/M3;J)Landroid/animation/Animator;", "Landroid/widget/ImageView;", "isCurrentlyInSearchMode", "animateSearchWidgetIcon", "(Landroid/widget/ImageView;Z)V", "setSearchWidgetIcon", "Lcom/apple/android/music/model/CoverArtworkRecipe;", "savedCoverRecipe", "createArtworkRecipeCover", "(Lcom/apple/android/music/mediaapi/models/Playlist;Lcom/apple/android/music/model/CoverArtworkRecipe;)V", "passPlaylistParam", "Landroid/view/View$OnClickListener;", "createPlaybackButtonClickListener", "(Z)Landroid/view/View$OnClickListener;", "handlePlaylistActionButtonClick", "regularButtons", "searchButtons", "isInSearchMode", "setPlaybackButtonsState", "(Landroid/view/View;Landroid/view/View;Z)V", "Landroid/animation/ValueAnimator;", "createPlaybackButtonCrossFadeAnimation", "(Landroid/view/View;Landroid/view/View;Z)Landroid/animation/ValueAnimator;", "isDirectlyRelatedContentSection", "(Ljava/lang/String;)Ljava/lang/Boolean;", "Le/i;", "Lo7/A;", "Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$b;", "Lcom/apple/android/music/collection/mediaapi/controller/b;", "getPlaylistPresenter", "()Lcom/apple/android/music/collection/mediaapi/controller/b;", "Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;", "Landroid/os/Bundle;", "STANDARD_SWOOSH_ITEMS_COLUMN_COUNT", "I", "PROFILE_SWOOSH_ITEMS_COLUMN_COUNT", "contributors", "Ljava/lang/String;", "Lo7/E;", "playlistPageViewController", "Lo7/E;", "Lcom/apple/android/music/mediaapi/models/Playlist;", "getPlaylist", "()Lcom/apple/android/music/mediaapi/models/Playlist;", "setPlaylist", "(Lcom/apple/android/music/mediaapi/models/Playlist;)V", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "pageData", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "getPageData", "()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "setPageData", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V", "suggestedItems", "Ljava/util/List;", "getSuggestedItems$app_fuseRelease", "()Ljava/util/List;", "setSuggestedItems$app_fuseRelease", "currentlyPreviewingSuggestedItem", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Z", "setInSearchMode", "(Z)V", "hasNoSearchResults", "getHasNoSearchResults", "setHasNoSearchResults", "softKeyboardVisibleHeight", "getSoftKeyboardVisibleHeight", "()I", "setSoftKeyboardVisibleHeight", "isLoadingMoreSearchResults", "setLoadingMoreSearchResults", "isHeaderExpanded", "setHeaderExpanded", "isHeaderAnimating", "setHeaderAnimating", "isHeaderExpandRequested", "Lkotlin/Pair;", "mPendingRestorePropertiesHeader", "Lkotlin/Pair;", "Landroidx/lifecycle/MutableLiveData;", "", "headerLiveImageUrls", "Landroidx/lifecycle/MutableLiveData;", "Lcom/airbnb/epoxy/M;", "mVisibilityTracker", "Lcom/airbnb/epoxy/M;", "LY7/b;", "mMotionMgrRegistry", "LY7/b;", "isUserPlaylistAndEditable", "LNj/r0;", "recipeCoverBitmapCreationJob", "LNj/r0;", "cachedHeader", "Lcom/airbnb/epoxy/l;", "buildPassCollabEnabled", "Ljava/lang/Boolean;", "Lm7/f;", "buildPassColorScheme", "Lm7/f;", "endSpacing", "itemSpacing", "peek", "getColorScheme", "()Lm7/f;", "colorScheme", "isDarkArtwork", "getArtworkBGColor", "artworkBGColor", "getArtworkColorScheme", "artworkColorScheme", "Companion", "e", "b", "Lcom/apple/android/music/common/MainActivityViewModel;", "mainViewModel", "", "profileAttribs", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaylistPageController extends com.airbnb.epoxy.paging.PagedListEpoxyController<com.apple.android.music.mediaapi.models.MediaEntity> implements Ha.a, p054c8.j {
    public static final int $stable = 8;
    private static final java.lang.String ADD_MUSIC_TARGET_ID = "addMusic";
    private static final float BLEND_MODE_ADD_THRESHOLD = 0.01f;
    private static final float BLEND_MODE_REMOVE_THRESHOLD = 0.99f;
    private static final java.lang.String COVER_ARTWORK_TOKEN_START = "rt.";
    public static final com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.C3262e Companion = null;
    private static final java.lang.String FILE_SCHEME = "file";
    private static final long HEADER_ANIMATION_DURATION = 250;
    private static final android.view.animation.PathInterpolator HEADER_ANIMATION_INTERPOLATOR = null;
    public static final java.lang.String HEADER_KEY = "Header";
    private static final com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.C3260c HEIGHT_PROPERTY = null;
    private static final boolean IS_STANDARD_ANIMATION_MODE = false;
    private static final long MAG_GLASS_ANIMATION_START_DELAY = 125;
    public static final java.lang.String MEDIA_ENTITY_EMPTY_ID = "empty_entity_id";
    private static final float OVERSCROLL_OVERSHOOT_TENSION = 0.0f;
    private static final com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.C3261d PAGE_LIST_PLAYLIST_ITEM_DIFF_CALLBACK = null;
    private static final java.lang.String REFRESH_SUGGESTED_TARGET_ID = "refreshSelectedSongs";
    private static final int STAGGERED_OVERSCROLL_END_ANIM_START_DELAY = 0;
    private static final java.lang.String SUGGESTED_LOCATION_NAME = "Suggested Songs";
    private static final java.lang.String SUGGESTED_SECTION_NAME = "Suggested";
    private static final java.lang.String TAG = "PlaylistPageController";
    private final int PROFILE_SWOOSH_ITEMS_COLUMN_COUNT;
    private final int STANDARD_SWOOSH_ITEMS_COLUMN_COUNT;
    private final com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.InterfaceC3259b addMusicCallback;
    private final android.os.Bundle arguments;
    private java.lang.Boolean buildPassCollabEnabled;
    private p258m7.f buildPassColorScheme;
    private com.airbnb.epoxy.AbstractC3235l cachedHeader;
    private final p297o7.A callbacks;
    private final p089e.i context;
    private final java.lang.String contributors;
    private com.apple.android.music.mediaapi.models.MediaEntity currentlyPreviewingSuggestedItem;
    private final int endSpacing;
    private final com.apple.android.music.viewmodel.FloatingElementsViewModel floatingElementsViewModel;
    private boolean hasNoSearchResults;
    private final androidx.lifecycle.MutableLiveData<java.lang.String[]> headerLiveImageUrls;
    private boolean isHeaderAnimating;
    private boolean isHeaderExpandRequested;
    private boolean isHeaderExpanded;
    private boolean isInSearchMode;
    private boolean isLoadingMoreSearchResults;
    private boolean isUserPlaylistAndEditable;
    private final int itemSpacing;
    private final Y7.b mMotionMgrRegistry;
    private kotlin.Pair<java.lang.Long, java.lang.Boolean> mPendingRestorePropertiesHeader;
    private final com.airbnb.epoxy.M mVisibilityTracker;
    private com.apple.android.music.mediaapi.repository.MediaApiResponse pageData;
    private final int peek;
    private com.apple.android.music.mediaapi.models.Playlist playlist;
    private final p297o7.E playlistPageViewController;
    private final com.apple.android.music.collection.mediaapi.controller.b playlistPresenter;
    private Nj.InterfaceC1721r0 recipeCoverBitmapCreationJob;
    private int softKeyboardVisibleHeight;
    private java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> suggestedItems;

    /* JADX INFO: compiled from: MusicApp */
    public static final class A extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f38499a;

        public A(p089e.i r1) {
                r0 = this;
                r0.f38499a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                e.i r0 = r0.f38499a
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class B implements android.view.View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.view.TextureView f38500a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Y7.d f38501b;

        public B(android.view.TextureView r1, Y7.d r2) {
                r0 = this;
                r0.<init>()
                r0.f38500a = r1
                r0.f38501b = r2
                return
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
                r0 = this;
                r1.removeOnLayoutChangeListener(r0)
                android.view.TextureView r2 = r0.f38500a
                android.view.TextureView$SurfaceTextureListener r3 = r2.getSurfaceTextureListener()
                Y7.d r0 = r0.f38501b
                if (r3 != r0) goto L21
                int r3 = r1.getWidth()
                int r1 = r1.getHeight()
                r0.f(r3, r1)
                android.graphics.SurfaceTexture r1 = r2.getSurfaceTexture()
                if (r1 == 0) goto L21
                r0.d(r1)
            L21:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$createArtworkRecipeCover$1", f = "PlaylistPageController.kt", l = {3171}, m = "invokeSuspend")
    public static final class C extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38502a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p123fc.d f38503b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p338q8.E2 f38504c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.PlaylistPageController f38505d;

        public C(p123fc.d r1, p338q8.E2 r2, com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r3, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.C> r4) {
                r0 = this;
                r0.f38503b = r1
                r0.f38504c = r2
                r0.f38505d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$C r3 = new com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$C
                q8.E2 r0 = r2.f38504c
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1 = r2.f38505d
                fc.d r2 = r2.f38503b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$C r0 = (com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.C) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f38502a
                fc.d r2 = r5.f38503b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r6)
                goto L2c
            Lf:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L17:
                p020ai.r.b(r6)
                Qj.x0 r6 = r2.getOnBitmapGenerated()
                Qj.a0 r1 = new Qj.a0
                r1.<init>(r6)
                r5.f38502a = r3
                java.lang.Object r6 = com.apple.android.music.library3.Q0.v(r1, r5)
                if (r6 != r0) goto L2c
                return r0
            L2c:
                android.graphics.Bitmap r6 = (android.graphics.Bitmap) r6
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.access$getTAG$cp()
                java.util.Objects.toString(r6)
                q8.E2 r0 = r5.f38504c
                android.view.View r1 = r0.f30564d
                r3 = 8
                r1.setVisibility(r3)
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r5 = r5.f38505d
                e.i r1 = com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.access$getContext$p(r5)
                android.content.res.Resources r1 = r1.getResources()
                r3 = 2131165289(0x7f070069, float:1.794479E38)
                int r1 = r1.getDimensionPixelSize(r3)
                r3 = 0
                android.graphics.Bitmap r3 = android.graphics.Bitmap.createScaledBitmap(r6, r1, r1, r3)
                java.lang.String r4 = "createScaledBitmap(...)"
                kotlin.jvm.internal.l.f(r3, r4)
                java.lang.String r4 = "null cannot be cast to non-null type android.view.ViewGroup"
                androidx.constraintlayout.widget.ConstraintLayout r0 = r0.f69837Y
                kotlin.jvm.internal.l.e(r0, r4)
                android.graphics.Bitmap r0 = r5.getBitmapFromLayoutWithComposeView(r0, r1, r1, r3)
                Qj.y0 r1 = r2.f58088k
                r2 = 0
                r1.setValue(r2)
                if (r3 == r6) goto L6e
                r3.recycle()
            L6e:
                r6.recycle()
                e.i r6 = com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.access$getContext$p(r5)
                long r1 = java.lang.System.currentTimeMillis()
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r4 = "plCover-"
                r3.<init>(r4)
                r3.append(r1)
                java.lang.String r1 = ".png"
                r3.append(r1)
                java.lang.String r1 = r3.toString()
                java.lang.String r6 = p453w7.c0.b(r0, r6, r1)
                if (r6 == 0) goto La4
                androidx.lifecycle.MutableLiveData r1 = com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.access$getHeaderLiveImageUrls$p(r5)
                java.lang.String[] r2 = new java.lang.String[]{r6}
                r1.postValue(r2)
                o7.A r5 = com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.access$getCallbacks$p(r5)
                r5.p(r6)
            La4:
                r0.recycle()
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class D implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p277n7.a.C0776a f38506a;

        public D(p277n7.a.C0776a r1) {
                r0 = this;
                r0.<init>()
                r0.f38506a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r2, java.lang.Integer r3) {
                r1 = this;
                z0.n r2 = (p506z0.InterfaceC6988n) r2
                java.lang.Number r3 = (java.lang.Number) r3
                int r3 = r3.intValue()
                r3 = r3 & 3
                r0 = 2
                if (r3 != r0) goto L18
                boolean r3 = r2.j()
                if (r3 != 0) goto L14
                goto L18
            L14:
                r2.I()
                goto L26
            L18:
                n7.a$a r1 = r1.f38506a
                p1.a r1 = r1.f65771h
                if (r1 != 0) goto L1f
                goto L26
            L1f:
                int r3 = p312p1.AbstractC5643a.f67873j
                r3 = 8
                r1.a(r2, r3)
            L26:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class E extends android.animation.AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f38507a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ android.view.View f38508b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ android.view.View f38509c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.PlaylistPageController f38510d;

        public E(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1, android.view.View r2, android.view.View r3, boolean r4) {
                r0 = this;
                r0.f38507a = r4
                r0.f38508b = r2
                r0.f38509c = r3
                r0.f38510d = r1
                r0.<init>()
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r3) {
                r2 = this;
                java.lang.String r0 = "animation"
                kotlin.jvm.internal.l.g(r3, r0)
                boolean r3 = r2.f38507a
                r3 = r3 ^ 1
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0 = r2.f38510d
                android.view.View r1 = r2.f38508b
                android.view.View r2 = r2.f38509c
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.access$setPlaybackButtonsState(r0, r1, r2, r3)
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(android.animation.Animator r2) {
                r1 = this;
                java.lang.String r0 = "animation"
                kotlin.jvm.internal.l.g(r2, r0)
                boolean r2 = r1.f38507a
                r0 = 0
                if (r2 == 0) goto L10
                android.view.View r1 = r1.f38508b
                r1.setVisibility(r0)
                return
            L10:
                android.view.View r1 = r1.f38509c
                r1.setVisibility(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class F implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.view.View f38511a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.PlaylistPageController f38512b;

        public F(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1, android.view.View r2) {
                r0 = this;
                r0.<init>()
                r0.f38511a = r2
                r0.f38512b = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r1 = this;
                android.view.View r0 = r1.f38511a
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1 = r1.f38512b
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.access$centerViewInRemainingScreenSpace(r1, r0)
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3258a implements androidx.lifecycle.B {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.PlaylistPageController f38513a;

        public C3258a(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1) {
                r0 = this;
                r0.<init>()
                r0.f38513a = r1
                return
        }

        @androidx.lifecycle.L(androidx.lifecycle.AbstractC2922u.a.ON_STOP)
        public final void pauseAllMotion() {
                r0 = this;
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0 = r0.f38513a
                r0.pauseMotion()
                return
        }

        @androidx.lifecycle.L(androidx.lifecycle.AbstractC2922u.a.ON_DESTROY)
        public final void removeSelf() {
                r1 = this;
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.access$getTAG$cp()
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0 = r1.f38513a
                o7.A r0 = com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.access$getCallbacks$p(r0)
                androidx.lifecycle.C r0 = r0.getViewLifecycleOwner()
                androidx.lifecycle.u r0 = r0.getLifecycle()
                r0.d(r1)
                return
        }

        @androidx.lifecycle.L(androidx.lifecycle.AbstractC2922u.a.ON_START)
        public final void restartMotionOnVisibleCards() {
                r0 = this;
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0 = r0.f38513a
                r0.restartMotion()
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC3259b {
        void k0();

        void startAddMusicMode();
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3260c extends android.util.Property<android.view.View, java.lang.Integer> {
        @Override // android.util.Property
        public final java.lang.Integer get(android.view.View r1) {
                r0 = this;
                android.view.View r1 = (android.view.View) r1
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r1, r0)
                r0 = 0
                return r0
        }

        @Override // android.util.Property
        public final void set(android.view.View r1, java.lang.Integer r2) {
                r0 = this;
                android.view.View r1 = (android.view.View) r1
                java.lang.Number r2 = (java.lang.Number) r2
                int r0 = r2.intValue()
                java.lang.String r2 = "view"
                kotlin.jvm.internal.l.g(r1, r2)
                android.view.ViewGroup$LayoutParams r2 = r1.getLayoutParams()
                if (r2 == 0) goto L1c
                r2.height = r0
                r1.setLayoutParams(r2)
                r1.requestLayout()
                return
            L1c:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                java.lang.String r1 = "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"
                r0.<init>(r1)
                throw r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3261d extends androidx.recyclerview.widget.m.e<com.apple.android.music.mediaapi.models.MediaEntity> {
        @Override // androidx.recyclerview.widget.m.e
        public final boolean a(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.mediaapi.models.MediaEntity r2) {
                r0 = this;
                com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
                com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
                java.lang.String r0 = "oldItem"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "newItem"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.equals(r2)
                r0 = 0
                return r0
        }

        @Override // androidx.recyclerview.widget.m.e
        public final boolean b(com.apple.android.music.mediaapi.models.MediaEntity r5, com.apple.android.music.mediaapi.models.MediaEntity r6) {
                r4 = this;
                com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
                com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
                java.lang.String r4 = "oldItem"
                kotlin.jvm.internal.l.g(r5, r4)
                java.lang.String r4 = "newItem"
                kotlin.jvm.internal.l.g(r6, r4)
                java.lang.String r4 = r5.getId()
                java.lang.String r0 = r6.getId()
                boolean r4 = kotlin.jvm.internal.l.c(r4, r0)
                r0 = 0
                if (r4 == 0) goto L4e
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r5.getLibraryAttributes()
                boolean r1 = r4 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
                if (r1 == 0) goto L28
                com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r4 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r4
                goto L29
            L28:
                r4 = r0
            L29:
                r1 = -1
                if (r4 == 0) goto L31
                int r4 = r4.getPositionInPlaylist()
                goto L32
            L31:
                r4 = r1
            L32:
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r6.getLibraryAttributes()
                boolean r3 = r2 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
                if (r3 == 0) goto L3d
                com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r2 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r2
                goto L3e
            L3d:
                r2 = r0
            L3e:
                if (r2 == 0) goto L45
                int r2 = r2.getPositionInPlaylist()
                goto L46
            L45:
                r2 = r1
            L46:
                if (r4 == r1) goto L4e
                if (r2 == r1) goto L4e
                if (r4 != r2) goto L4e
                r4 = 1
                goto L4f
            L4e:
                r4 = 0
            L4f:
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r5.getLibraryAttributes()
                boolean r1 = r5 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
                if (r1 == 0) goto L5a
                com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r5 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r5
                goto L5b
            L5a:
                r5 = r0
            L5b:
                if (r5 == 0) goto L60
                r5.getPositionInPlaylist()
            L60:
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r6.getLibraryAttributes()
                boolean r6 = r5 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
                if (r6 == 0) goto L6b
                r0 = r5
                com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r0 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r0
            L6b:
                if (r0 == 0) goto L70
                r0.getPositionInPlaylist()
            L70:
                return r4
        }

        @Override // androidx.recyclerview.widget.m.e
        public final java.lang.Object c(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.mediaapi.models.MediaEntity r2) {
                r0 = this;
                com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
                com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
                java.lang.String r0 = "oldItem"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "newItem"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.access$getTAG$cp()
                r2.toString()
                return r2
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3262e {
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3263f extends com.apple.android.music.K {

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.PlaylistPageController f38514e0;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.Playlist f38515f0;

        public C3263f(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1, com.apple.android.music.mediaapi.models.Playlist r2) {
                r0 = this;
                r0.f38514e0 = r1
                r0.f38515f0 = r2
                r0.<init>()
                return
        }

        @Override // com.airbnb.epoxy.D
        public final /* bridge */ /* synthetic */ void E(com.airbnb.epoxy.AbstractC3243u r1) {
                r0 = this;
                com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
                r0.N(r1)
                return
        }

        @Override // com.airbnb.epoxy.D
        public final /* bridge */ /* synthetic */ void F(com.airbnb.epoxy.AbstractC3243u r1) {
                r0 = this;
                com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
                r0.O(r1)
                return
        }

        public final void N(com.airbnb.epoxy.AbstractC3235l.a r3) {
                r2 = this;
                java.lang.String r0 = "vh"
                kotlin.jvm.internal.l.g(r3, r0)
                androidx.databinding.ViewDataBinding r3 = r3.f37500a
                boolean r0 = r3 instanceof p338q8.J3
                if (r0 == 0) goto Le
                q8.J3 r3 = (p338q8.J3) r3
                goto Lf
            Le:
                r3 = 0
            Lf:
                if (r3 == 0) goto L27
                java.lang.String r0 = r3.f70242s0
                if (r0 == 0) goto L27
                java.lang.String r1 = "videoTexture"
                android.view.TextureView r3 = r3.f70239p0
                kotlin.jvm.internal.l.f(r3, r1)
                com.apple.android.music.mediaapi.models.Playlist r1 = r2.f38515f0
                java.lang.String r1 = r1.getTitle()
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r2 = r2.f38514e0
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.access$createAndAssignMotionManager(r2, r3, r0, r1)
            L27:
                return
        }

        public final void O(com.airbnb.epoxy.AbstractC3235l.a r3) {
                r2 = this;
                java.lang.String r2 = "vh"
                kotlin.jvm.internal.l.g(r3, r2)
                androidx.databinding.ViewDataBinding r2 = r3.f37500a
                boolean r3 = r2 instanceof p338q8.J3
                r0 = 0
                if (r3 == 0) goto Lf
                q8.J3 r2 = (p338q8.J3) r2
                goto L10
            Lf:
                r2 = r0
            L10:
                if (r2 == 0) goto L28
                android.view.TextureView r2 = r2.f70239p0
                android.view.TextureView$SurfaceTextureListener r3 = r2.getSurfaceTextureListener()
                boolean r1 = r3 instanceof Y7.d
                if (r1 == 0) goto L1f
                Y7.d r3 = (Y7.d) r3
                goto L20
            L1f:
                r3 = r0
            L20:
                if (r3 == 0) goto L28
                r3.e()
                r2.setSurfaceTextureListener(r0)
            L28:
                return
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        public final /* bridge */ /* synthetic */ void u(java.lang.Object r1) {
                r0 = this;
                com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
                r0.N(r1)
                return
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        public final /* bridge */ /* synthetic */ void v(java.lang.Object r1) {
                r0 = this;
                com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
                r0.O(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends com.apple.android.music.L {

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.PlaylistPageController f38516h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.Playlist f38517i0;

        public g(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1, com.apple.android.music.mediaapi.models.Playlist r2) {
                r0 = this;
                r0.f38516h0 = r1
                r0.f38517i0 = r2
                r0.<init>()
                return
        }

        @Override // com.airbnb.epoxy.D
        public final /* bridge */ /* synthetic */ void E(com.airbnb.epoxy.AbstractC3243u r1) {
                r0 = this;
                com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
                r0.N(r1)
                return
        }

        @Override // com.airbnb.epoxy.D
        public final /* bridge */ /* synthetic */ void F(com.airbnb.epoxy.AbstractC3243u r1) {
                r0 = this;
                com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
                r0.O(r1)
                return
        }

        public final void N(com.airbnb.epoxy.AbstractC3235l.a r3) {
                r2 = this;
                java.lang.String r0 = "vh"
                kotlin.jvm.internal.l.g(r3, r0)
                androidx.databinding.ViewDataBinding r3 = r3.f37500a
                boolean r0 = r3 instanceof p338q8.M3
                if (r0 == 0) goto Le
                q8.M3 r3 = (p338q8.M3) r3
                goto Lf
            Le:
                r3 = 0
            Lf:
                if (r3 == 0) goto L27
                java.lang.String r0 = r3.f70503s0
                if (r0 == 0) goto L27
                java.lang.String r1 = "motionView"
                android.view.TextureView r3 = r3.f70497m0
                kotlin.jvm.internal.l.f(r3, r1)
                com.apple.android.music.mediaapi.models.Playlist r1 = r2.f38517i0
                java.lang.String r1 = r1.getTitle()
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r2 = r2.f38516h0
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.access$createAndAssignMotionManager(r2, r3, r0, r1)
            L27:
                return
        }

        public final void O(com.airbnb.epoxy.AbstractC3235l.a r3) {
                r2 = this;
                java.lang.String r2 = "vh"
                kotlin.jvm.internal.l.g(r3, r2)
                androidx.databinding.ViewDataBinding r2 = r3.f37500a
                boolean r3 = r2 instanceof p338q8.M3
                r0 = 0
                if (r3 == 0) goto Lf
                q8.M3 r2 = (p338q8.M3) r2
                goto L10
            Lf:
                r2 = r0
            L10:
                if (r2 == 0) goto L28
                android.view.TextureView r2 = r2.f70497m0
                android.view.TextureView$SurfaceTextureListener r3 = r2.getSurfaceTextureListener()
                boolean r1 = r3 instanceof Y7.d
                if (r1 == 0) goto L1f
                Y7.d r3 = (Y7.d) r3
                goto L20
            L1f:
                r3 = r0
            L20:
                if (r3 == 0) goto L28
                r3.e()
                r2.setSurfaceTextureListener(r0)
            L28:
                return
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        public final /* bridge */ /* synthetic */ void u(java.lang.Object r1) {
                r0 = this;
                com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
                r0.N(r1)
                return
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        public final /* bridge */ /* synthetic */ void v(java.lang.Object r1) {
                r0 = this;
                com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
                r0.O(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h implements com.airbnb.epoxy.h0<com.apple.android.music.K, com.airbnb.epoxy.AbstractC3235l.a> {
        @Override // com.airbnb.epoxy.h0
        public final void a(com.airbnb.epoxy.AbstractC3235l r1, com.airbnb.epoxy.AbstractC3235l.a r2, float r3, float r4, int r5, int r6) {
                r0 = this;
                com.apple.android.music.K r1 = (com.apple.android.music.K) r1
                r0 = 0
                if (r2 == 0) goto L8
                androidx.databinding.ViewDataBinding r1 = r2.f37500a
                goto L9
            L8:
                r1 = r0
            L9:
                boolean r2 = r1 instanceof p338q8.J3
                if (r2 == 0) goto L10
                r0 = r1
                q8.J3 r0 = (p338q8.J3) r0
            L10:
                if (r0 == 0) goto L5a
                android.view.TextureView r1 = r0.f70239p0
                android.view.TextureView$SurfaceTextureListener r1 = r1.getSurfaceTextureListener()
                java.lang.String r0 = r0.f70242s0
                if (r0 == 0) goto L5a
                boolean r0 = r1 instanceof Y7.d
                if (r0 == 0) goto L5a
                r0 = 1120403456(0x42c80000, float:100.0)
                int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                r2 = 0
                if (r0 >= 0) goto L2b
                int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
                if (r0 != 0) goto L34
            L2b:
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.access$getTAG$cp()
                r0 = r1
                Y7.d r0 = (Y7.d) r0
                r0.c()
            L34:
                int r0 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
                if (r0 <= 0) goto L48
                r0 = r1
                Y7.d r0 = (Y7.d) r0
                boolean r4 = r0.c()
                if (r4 != 0) goto L48
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.access$getTAG$cp()
                r0.b()
                return
            L48:
                int r0 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
                if (r0 > 0) goto L5a
                Y7.d r1 = (Y7.d) r1
                boolean r0 = r1.c()
                if (r0 == 0) goto L5a
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.access$getTAG$cp()
                r1.a()
            L5a:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f38518a;

        public i(p089e.i r1) {
                r0 = this;
                r0.f38518a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r0 = this;
                e.i r0 = r0.f38518a
                androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f38519a;

        public j(p089e.i r1) {
                r0 = this;
                r0.f38519a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                e.i r0 = r0.f38519a
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f38520a;

        public k(p089e.i r1) {
                r0 = this;
                r0.f38520a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                e.i r0 = r0.f38520a
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l implements android.view.View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.PlaylistPageController f38521a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.L f38522b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p338q8.M3 f38523c;

        public l(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1, com.apple.android.music.L r2, p338q8.M3 r3) {
                r0 = this;
                r0.<init>()
                r0.f38521a = r1
                r0.f38522b = r2
                r0.f38523c = r3
                return
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
                r0 = this;
                r1.removeOnLayoutChangeListener(r0)
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.access$getTAG$cp()
                r1.getHeight()
                int r2 = r1.getHeight()
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                r3 = 2131363972(0x7f0a0884, float:1.8347768E38)
                r1.setTag(r3, r2)
                com.apple.android.music.L r1 = r0.f38522b
                kotlin.jvm.internal.l.d(r1)
                q8.M3 r2 = r0.f38523c
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0 = r0.f38521a
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.access$checkPendingRestoreHeader(r0, r1, r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p338q8.M3 f38524a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.PlaylistPageController f38525b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.Integer f38526c;

        public m(com.google.android.flexbox.FlexboxLayout r1, p338q8.M3 r2, com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r3, java.lang.Integer r4) {
                r0 = this;
                r0.<init>()
                r0.f38524a = r2
                r0.f38525b = r3
                r0.f38526c = r4
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r6 = this;
                q8.M3 r0 = r6.f38524a
                com.google.android.flexbox.FlexboxLayout r1 = r0.f70484Z
                java.util.List r1 = r1.getFlexLines()
                int r1 = r1.size()
                com.apple.android.music.common.views.CustomTextView r2 = r0.f70483Y
                com.apple.android.music.common.views.CustomTextView r3 = r0.f70485a0
                r4 = 1
                r5 = 8
                if (r1 != r4) goto L3d
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1 = r6.f38525b
                e.i r1 = com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.access$getContext$p(r1)
                java.lang.Integer r6 = r6.f38526c
                boolean r6 = com.apple.android.music.collection.mediaapi.controller.b.c.h(r1, r6)
                if (r6 == 0) goto L3d
                java.lang.String r6 = r0.f70507w0
                if (r6 == 0) goto L36
                boolean r6 = Gj.A.Q(r6)
                if (r6 == 0) goto L2e
                goto L36
            L2e:
                r6 = 0
                r3.setVisibility(r6)
                r2.setVisibility(r5)
                return
            L36:
                r3.setVisibility(r5)
                r2.setVisibility(r5)
                return
            L3d:
                r3.setVisibility(r5)
                r2.setVisibility(r5)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n implements android.view.View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.PlaylistPageController f38527a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.K f38528b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p338q8.J3 f38529c;

        public n(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1, com.apple.android.music.K r2, p338q8.J3 r3) {
                r0 = this;
                r0.<init>()
                r0.f38527a = r1
                r0.f38528b = r2
                r0.f38529c = r3
                return
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
                r0 = this;
                r1.removeOnLayoutChangeListener(r0)
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.access$getTAG$cp()
                r1.getHeight()
                int r2 = r1.getHeight()
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                r3 = 2131363972(0x7f0a0884, float:1.8347768E38)
                r1.setTag(r3, r2)
                com.apple.android.music.K r1 = r0.f38528b
                kotlin.jvm.internal.l.d(r1)
                q8.J3 r2 = r0.f38529c
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0 = r0.f38527a
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.access$checkPendingRestoreHeader(r0, r1, r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p338q8.J3 f38530a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.PlaylistPageController f38531b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.Integer f38532c;

        public o(com.google.android.flexbox.FlexboxLayout r1, p338q8.J3 r2, com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r3, java.lang.Integer r4) {
                r0 = this;
                r0.<init>()
                r0.f38530a = r2
                r0.f38531b = r3
                r0.f38532c = r4
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r6 = this;
                q8.J3 r0 = r6.f38530a
                com.google.android.flexbox.FlexboxLayout r1 = r0.f70225b0
                java.util.List r1 = r1.getFlexLines()
                int r1 = r1.size()
                com.apple.android.music.common.views.CustomTextView r2 = r0.f70224a0
                com.apple.android.music.common.views.CustomTextView r3 = r0.f70226c0
                r4 = 1
                r5 = 8
                if (r1 != r4) goto L41
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1 = r6.f38531b
                e.i r1 = com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.access$getContext$p(r1)
                java.lang.Integer r6 = r6.f38532c
                boolean r6 = com.apple.android.music.collection.mediaapi.controller.b.c.h(r1, r6)
                if (r6 == 0) goto L41
                java.lang.String r6 = r0.f70246w0
                if (r6 == 0) goto L38
                boolean r6 = Gj.A.Q(r6)
                if (r6 == 0) goto L2e
                goto L38
            L2e:
                r6 = 0
                r3.setVisibility(r6)
                if (r2 == 0) goto L49
                r2.setVisibility(r5)
                return
            L38:
                r3.setVisibility(r5)
                if (r2 == 0) goto L49
                r2.setVisibility(r5)
                return
            L41:
                r3.setVisibility(r5)
                if (r2 == 0) goto L49
                r2.setVisibility(r5)
            L49:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class p implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.view.View f38533a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.PlaylistPageController f38534b;

        public p(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1, android.view.View r2) {
                r0 = this;
                r0.<init>()
                r0.f38533a = r2
                r0.f38534b = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r1 = this;
                android.view.View r0 = r1.f38533a
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1 = r1.f38534b
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.access$centerViewInRemainingScreenSpace(r1, r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class q implements android.animation.Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.PlaylistPageController f38535a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f38536b;

        public q(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1, boolean r2) {
                r0 = this;
                r0.<init>()
                r0.f38535a = r1
                r0.f38536b = r2
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(android.animation.Animator r1) {
                r0 = this;
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r1) {
                r0 = this;
                boolean r1 = r0.f38536b
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0 = r0.f38535a
                r0.setHeaderExpanded(r1)
                r1 = 0
                r0.setHeaderAnimating(r1)
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(android.animation.Animator r1) {
                r0 = this;
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(android.animation.Animator r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$animateHeader$magGlassAnimationAction$1$1$1", f = "PlaylistPageController.kt", l = {2657}, m = "invokeSuspend")
    public static final class r extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38537a;

        public r() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$r r0 = new com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$r
                r1 = 2
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$r r0 = (com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.r) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f38537a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L23
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f38537a = r2
                r1 = 125(0x7d, double:6.2E-322)
                java.lang.Object r3 = Nj.S.b(r1, r3)
                if (r3 != r0) goto L23
                return r0
            L23:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class s implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p338q8.J3 f38538a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ android.animation.ObjectAnimator f38539b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ android.animation.ValueAnimator f38540c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ android.animation.ObjectAnimator f38541d;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements android.view.View.OnLayoutChangeListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ android.animation.ObjectAnimator f38542a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ android.animation.ValueAnimator f38543b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ android.animation.ObjectAnimator f38544c;

            public a(android.animation.ObjectAnimator r1, android.animation.ValueAnimator r2, android.animation.ObjectAnimator r3) {
                    r0 = this;
                    r0.<init>()
                    r0.f38542a = r1
                    r0.f38543b = r2
                    r0.f38544c = r3
                    return
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
                    r0 = this;
                    r1.removeOnLayoutChangeListener(r0)
                    android.animation.ObjectAnimator r1 = r0.f38542a
                    r1.end()
                    android.animation.ValueAnimator r1 = r0.f38543b
                    r1.end()
                    android.animation.ObjectAnimator r0 = r0.f38544c
                    if (r0 == 0) goto L14
                    r0.end()
                L14:
                    return
            }
        }

        public s(p338q8.J3 r1, android.animation.ObjectAnimator r2, android.animation.ValueAnimator r3, android.animation.ObjectAnimator r4) {
                r0 = this;
                r0.<init>()
                r0.f38538a = r1
                r0.f38539b = r2
                r0.f38540c = r3
                r0.f38541d = r4
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r4 = this;
                q8.J3 r0 = r4.f38538a
                androidx.constraintlayout.widget.ConstraintLayout r0 = r0.f70232i0
                boolean r1 = r0.isInLayout()
                if (r1 != 0) goto L13
                boolean r1 = r0.isLayoutRequested()
                if (r1 != 0) goto L13
                r0.requestLayout()
            L13:
                java.lang.String r1 = "collectionPageHeader"
                kotlin.jvm.internal.l.f(r0, r1)
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$s$a r1 = new com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$s$a
                android.animation.ValueAnimator r2 = r4.f38540c
                android.animation.ObjectAnimator r3 = r4.f38541d
                android.animation.ObjectAnimator r4 = r4.f38539b
                r1.<init>(r4, r2, r3)
                r0.addOnLayoutChangeListener(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class t implements android.animation.Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p338q8.J3 f38545a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ android.animation.ObjectAnimator f38546b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ android.animation.ValueAnimator f38547c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ android.animation.ObjectAnimator f38548d;

        public t(p338q8.J3 r1, android.animation.ObjectAnimator r2, android.animation.ValueAnimator r3, android.animation.ObjectAnimator r4) {
                r0 = this;
                r0.<init>()
                r0.f38545a = r1
                r0.f38546b = r2
                r0.f38547c = r3
                r0.f38548d = r4
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(android.animation.Animator r1) {
                r0 = this;
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r4) {
                r3 = this;
                q8.J3 r4 = r3.f38545a
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$s r0 = new com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$s
                android.animation.ValueAnimator r1 = r3.f38547c
                android.animation.ObjectAnimator r2 = r3.f38548d
                android.animation.ObjectAnimator r3 = r3.f38546b
                r0.<init>(r4, r3, r1, r2)
                androidx.constraintlayout.widget.ConstraintLayout r3 = r4.f70232i0
                r3.post(r0)
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(android.animation.Animator r1) {
                r0 = this;
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(android.animation.Animator r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class u extends android.graphics.drawable.Animatable2.AnimationCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.graphics.drawable.AnimatedVectorDrawable f38549a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ android.widget.ImageView f38550b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f38551c;

        public u(android.graphics.drawable.AnimatedVectorDrawable r1, android.widget.ImageView r2, int r3) {
                r0 = this;
                r0.f38549a = r1
                r0.f38550b = r2
                r0.f38551c = r3
                r0.<init>()
                return
        }

        @Override // android.graphics.drawable.Animatable2.AnimationCallback
        public final void onAnimationEnd(android.graphics.drawable.Drawable r1) {
                r0 = this;
                android.graphics.drawable.AnimatedVectorDrawable r1 = r0.f38549a
                r1.unregisterAnimationCallback(r0)
                android.widget.ImageView r1 = r0.f38550b
                int r0 = r0.f38551c
                r1.setImageResource(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class v extends p451w5.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p451w5.d f38552b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ android.widget.ImageView f38553c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f38554d;

        public v(p451w5.d r1, android.widget.ImageView r2, int r3) {
                r0 = this;
                r0.f38552b = r1
                r0.f38553c = r2
                r0.f38554d = r3
                r0.<init>()
                return
        }

        @Override // p451w5.c
        public final void a(android.graphics.drawable.Drawable r1) {
                r0 = this;
                w5.d r1 = r0.f38552b
                r1.c(r0)
                android.widget.ImageView r1 = r0.f38553c
                int r0 = r0.f38554d
                r1.setImageResource(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class w implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p338q8.M3 f38555a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ android.animation.ObjectAnimator f38556b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ android.animation.ObjectAnimator f38557c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements android.view.View.OnLayoutChangeListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ android.animation.ObjectAnimator f38558a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ android.animation.ObjectAnimator f38559b;

            public a(android.animation.ObjectAnimator r1, android.animation.ObjectAnimator r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f38558a = r1
                    r0.f38559b = r2
                    return
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
                    r0 = this;
                    r1.removeOnLayoutChangeListener(r0)
                    android.animation.ObjectAnimator r1 = r0.f38558a
                    r1.end()
                    android.animation.ObjectAnimator r0 = r0.f38559b
                    r0.end()
                    return
            }
        }

        public w(p338q8.M3 r1, android.animation.ObjectAnimator r2, android.animation.ObjectAnimator r3) {
                r0 = this;
                r0.<init>()
                r0.f38555a = r1
                r0.f38556b = r2
                r0.f38557c = r3
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r3 = this;
                q8.M3 r0 = r3.f38555a
                androidx.constraintlayout.widget.ConstraintLayout r0 = r0.f70491g0
                boolean r1 = r0.isInLayout()
                if (r1 != 0) goto L13
                boolean r1 = r0.isLayoutRequested()
                if (r1 != 0) goto L13
                r0.requestLayout()
            L13:
                java.lang.String r1 = "collectionPageHeader"
                kotlin.jvm.internal.l.f(r0, r1)
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$w$a r1 = new com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$w$a
                android.animation.ObjectAnimator r2 = r3.f38556b
                android.animation.ObjectAnimator r3 = r3.f38557c
                r1.<init>(r2, r3)
                r0.addOnLayoutChangeListener(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class x implements android.animation.Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p338q8.M3 f38560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ android.animation.ObjectAnimator f38561b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ android.animation.ObjectAnimator f38562c;

        public x(p338q8.M3 r1, android.animation.ObjectAnimator r2, android.animation.ObjectAnimator r3) {
                r0 = this;
                r0.<init>()
                r0.f38560a = r1
                r0.f38561b = r2
                r0.f38562c = r3
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(android.animation.Animator r1) {
                r0 = this;
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r3) {
                r2 = this;
                q8.M3 r3 = r2.f38560a
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$w r0 = new com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$w
                android.animation.ObjectAnimator r1 = r2.f38561b
                android.animation.ObjectAnimator r2 = r2.f38562c
                r0.<init>(r3, r1, r2)
                androidx.constraintlayout.widget.ConstraintLayout r2 = r3.f70491g0
                r2.post(r0)
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(android.animation.Animator r1) {
                r0 = this;
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(android.animation.Animator r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class y extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f38563a;

        public y(p089e.i r1) {
                r0 = this;
                r0.f38563a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r0 = this;
                e.i r0 = r0.f38563a
                androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class z extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f38564a;

        public z(p089e.i r1) {
                r0 = this;
                r0.f38564a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                e.i r0 = r0.f38564a
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    static {
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$e r0 = new com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$e
            r0.<init>()
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.Companion = r0
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$d r0 = new com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$d
            r0.<init>()
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.PAGE_LIST_PLAYLIST_ITEM_DIFF_CALLBACK = r0
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$c r0 = new com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$c
            java.lang.String r1 = "height"
            java.lang.Class r2 = java.lang.Integer.TYPE
            r0.<init>(r2, r1)
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.HEIGHT_PROPERTY = r0
            java.lang.String r0 = p202ja.C5107c.b()
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            r2 = 2132019482(0x7f14091a, float:1.96773E38)
            java.lang.String r1 = r1.getString(r2)
            boolean r0 = r0.equals(r1)
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.IS_STANDARD_ANIMATION_MODE = r0
            if (r0 == 0) goto L34
            r1 = 0
            goto L37
        L34:
            r1 = 1063675494(0x3f666666, float:0.9)
        L37:
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.OVERSCROLL_OVERSHOOT_TENSION = r1
            if (r0 == 0) goto L3d
            r0 = 0
            goto L3f
        L3d:
            r0 = 20
        L3f:
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.STAGGERED_OVERSCROLL_END_ANIM_START_DELAY = r0
            android.view.animation.PathInterpolator r0 = new android.view.animation.PathInterpolator
            r1 = 1065353216(0x3f800000, float:1.0)
            r2 = 1048576000(0x3e800000, float:0.25)
            r3 = 1036831949(0x3dcccccd, float:0.1)
            r0.<init>(r2, r3, r2, r1)
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.HEADER_ANIMATION_INTERPOLATOR = r0
            return
    }

    public PlaylistPageController(p089e.i r8, p297o7.A r9, com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.InterfaceC3259b r10, com.apple.android.music.collection.mediaapi.controller.b r11, com.apple.android.music.viewmodel.FloatingElementsViewModel r12, android.os.Bundle r13) {
            r7 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "callbacks"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "addMusicCallback"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "playlistPresenter"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "floatingElementsViewModel"
            kotlin.jvm.internal.l.g(r12, r0)
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$d r4 = com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.PAGE_LIST_PLAYLIST_ITEM_DIFF_CALLBACK
            r2 = 0
            r3 = 0
            r5 = 3
            r6 = 0
            r1 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            r1.context = r8
            r1.callbacks = r9
            r1.addMusicCallback = r10
            r1.playlistPresenter = r11
            r1.floatingElementsViewModel = r12
            r1.arguments = r13
            android.content.res.Resources r7 = r8.getResources()
            r10 = 2131427359(0x7f0b001f, float:1.8476332E38)
            int r7 = r7.getInteger(r10)
            r1.STANDARD_SWOOSH_ITEMS_COLUMN_COUNT = r7
            android.content.res.Resources r7 = r8.getResources()
            r10 = 2131427361(0x7f0b0021, float:1.8476336E38)
            int r7 = r7.getInteger(r10)
            r1.PROFILE_SWOOSH_ITEMS_COLUMN_COUNT = r7
            java.lang.String r7 = "contributors"
            r1.contributors = r7
            o7.E r7 = new o7.E
            r7.<init>(r8)
            r1.playlistPageViewController = r7
            r7 = 1
            r1.isHeaderExpanded = r7
            r1.isHeaderExpandRequested = r7
            androidx.lifecycle.MutableLiveData r10 = new androidx.lifecycle.MutableLiveData
            r10.<init>()
            r1.headerLiveImageUrls = r10
            com.airbnb.epoxy.M r10 = new com.airbnb.epoxy.M
            r10.<init>()
            r1.mVisibilityTracker = r10
            Y7.b r10 = new Y7.b
            r10.<init>()
            r1.mMotionMgrRegistry = r10
            android.content.res.Resources r10 = r8.getResources()
            r11 = 2131165498(0x7f07013a, float:1.7945215E38)
            int r10 = r10.getDimensionPixelSize(r11)
            r1.endSpacing = r10
            android.content.res.Resources r10 = r8.getResources()
            r11 = 2131165485(0x7f07012d, float:1.7945188E38)
            int r10 = r10.getDimensionPixelSize(r11)
            r1.itemSpacing = r10
            android.content.res.Resources r8 = r8.getResources()
            r10 = 2131165486(0x7f07012e, float:1.794519E38)
            int r8 = r8.getDimensionPixelSize(r10)
            r1.peek = r8
            r1.setDebugLoggingEnabled(r7)
            androidx.lifecycle.C r7 = r9.getViewLifecycleOwner()
            androidx.lifecycle.u r7 = r7.getLifecycle()
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$a r8 = new com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$a
            r8.<init>(r1)
            r7.a(r8)
            return
    }

    public /* synthetic */ PlaylistPageController(p089e.i r8, p297o7.A r9, com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.InterfaceC3259b r10, com.apple.android.music.collection.mediaapi.controller.b r11, com.apple.android.music.viewmodel.FloatingElementsViewModel r12, android.os.Bundle r13, int r14, kotlin.jvm.internal.C5263g r15) {
            r7 = this;
            r14 = r14 & 32
            if (r14 == 0) goto L5
            r13 = 0
        L5:
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public static /* synthetic */ void A(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.apple.android.music.mediaapi.models.Playlist r1, android.view.View r2) {
            addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$47(r0, r1, r2)
            return
    }

    public static /* synthetic */ void B(android.graphics.drawable.GradientDrawable r0, m7.f.b r1, android.animation.ValueAnimator r2) {
            animateUberHeader$lambda$199$lambda$193$lambda$192(r0, r1, r2)
            return
    }

    public static /* synthetic */ void C(android.view.View[] r0, android.animation.ValueAnimator r1) {
            animateNonUberHeader$lambda$163(r0, r1)
            return
    }

    public static /* synthetic */ void D(boolean r0, android.view.View r1, android.view.View r2, android.animation.ValueAnimator r3) {
            createPlaybackButtonCrossFadeAnimation$lambda$209$lambda$208(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ void E(android.view.View[] r0, android.animation.ValueAnimator r1) {
            animateUberHeader$lambda$199$lambda$188(r0, r1)
            return
    }

    public static /* synthetic */ void F(com.apple.android.music.L r0, com.airbnb.epoxy.AbstractC3235l.a r1) {
            addHeaderModel$lambda$28$lambda$24(r0, r1)
            return
    }

    public static /* synthetic */ void G(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, int r2, android.widget.CompoundButton r3, boolean r4) {
            addTrackModel$lambda$91$lambda$90$lambda$89(r0, r1, r2, r3, r4)
            return
    }

    public static /* synthetic */ void H(java.lang.String r0, com.apple.android.music.mediaapi.models.Playlist r1, com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r2, com.apple.android.music.mediaapi.models.internals.Relationship r3, com.apple.android.music.F0 r4, com.airbnb.epoxy.AbstractC3235l.a r5, android.view.View r6, int r7) {
            addExtraSection$lambda$126$lambda$125(r0, r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public static /* synthetic */ void I(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.apple.android.music.mediaapi.models.Playlist r1, android.widget.CompoundButton r2, boolean r3) {
            addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$40(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ void J(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.C1 r2, com.airbnb.epoxy.AbstractC3235l.a r3, int r4) {
            addExtraSection$lambda$137$lambda$136$lambda$135$lambda$130(r0, r1, r2, r3, r4)
            return
    }

    public static /* synthetic */ void K(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.apple.android.music.Q r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            addNoSearchResultsModel$lambda$102$lambda$99(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ void L(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.apple.android.music.mediaapi.models.Playlist r1, java.lang.Integer r2, com.apple.android.music.L r3, com.airbnb.epoxy.AbstractC3235l.a r4, int r5) {
            addHeaderModel$lambda$28$lambda$22(r0, r1, r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ void M(android.widget.ImageView r0, android.animation.ValueAnimator r1) {
            animateUberHeader$lambda$199$lambda$196$lambda$195(r0, r1)
            return
    }

    public static /* synthetic */ void N(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.apple.android.music.mediaapi.models.Playlist r1, android.widget.CompoundButton r2, boolean r3) {
            addHeaderModel$lambda$10$lambda$9$lambda$8$lambda$7(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ void O(com.apple.android.music.Q r0, com.airbnb.epoxy.AbstractC3235l.a r1) {
            addNoSearchResultsModel$lambda$102$lambda$101(r0, r1)
            return
    }

    public static /* synthetic */ void P(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.apple.android.music.mediaapi.models.Playlist r1, android.view.View r2) {
            addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$42(r0, r1, r2)
            return
    }

    public static /* synthetic */ void Q(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, boolean r1, android.view.View r2) {
            createPlaybackButtonClickListener$lambda$205(r0, r1, r2)
            return
    }

    public static /* synthetic */ boolean R(int r1, com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r2, com.apple.android.music.mediaapi.models.MediaEntity r3, p337q7.e r4, q7.d.a r5, android.view.View r6, int r7) {
            r0 = r3
            r3 = r1
            r1 = r2
            r2 = r0
            boolean r1 = addTrackModel$lambda$91$lambda$85(r1, r2, r3, r4, r5, r6, r7)
            return r1
    }

    public static /* synthetic */ void S(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.apple.android.music.D0 r1, com.airbnb.epoxy.AbstractC3235l.a r2, android.view.View r3, int r4) {
            addModels$lambda$1$lambda$0(r0, r1, r2, r3, r4)
            return
    }

    public static /* synthetic */ void T(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, android.view.View r1) {
            addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$46(r0, r1)
            return
    }

    public static /* synthetic */ void U(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, java.lang.String r1, com.apple.android.music.mediaapi.models.Playlist r2, boolean r3, java.lang.Integer r4, com.apple.android.music.K r5, com.airbnb.epoxy.AbstractC3235l.a r6, int r7) {
            addHeaderModel$lambda$53$lambda$50(r0, r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public static /* synthetic */ void V(int r1, com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r2, com.apple.android.music.mediaapi.models.MediaEntity r3, p337q7.e r4, q7.d.a r5, android.view.View r6, int r7) {
            r0 = r3
            r3 = r1
            r1 = r2
            r2 = r0
            addTrackModel$lambda$91$lambda$84(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public static /* synthetic */ void W(com.apple.android.music.Z r0, com.airbnb.epoxy.AbstractC3235l.a r1) {
            showEmptyFavoritePlaylistMessage$lambda$97$lambda$96(r0, r1)
            return
    }

    public static /* synthetic */ void X(p338q8.M3 r0, int r1) {
            onDragOverScroll$lambda$149$lambda$148$lambda$147(r0, r1)
            return
    }

    public static /* synthetic */ void Y(int r1, com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r2, com.apple.android.music.mediaapi.models.MediaEntity r3, p337q7.e r4, q7.d.a r5, android.view.View r6, int r7) {
            r0 = r3
            r3 = r1
            r1 = r2
            r2 = r0
            addTrackModel$lambda$91$lambda$86(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public static /* synthetic */ void Z(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.apple.android.music.mediaapi.models.Playlist r1, com.apple.android.music.C3843p r2, com.airbnb.epoxy.AbstractC3235l.a r3, int r4) {
            addHeaderModel$lambda$10$lambda$9(r0, r1, r2, r3, r4)
            return
    }

    public static /* synthetic */ void a(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.apple.android.music.mediaapi.models.Playlist r1, android.view.View r2) {
            addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$41(r1, r0, r2)
            return
    }

    public static /* synthetic */ void a0(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.apple.android.music.mediaapi.models.Playlist r1, android.widget.CompoundButton r2, boolean r3) {
            addHeaderModel$lambda$28$lambda$22$lambda$21$lambda$14(r0, r1, r2, r3)
            return
    }

    public static final /* synthetic */ void access$centerViewInRemainingScreenSpace(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, android.view.View r1) {
            r0.centerViewInRemainingScreenSpace(r1)
            return
    }

    public static final /* synthetic */ void access$checkPendingRestoreHeader(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.airbnb.epoxy.AbstractC3245w r1, androidx.databinding.ViewDataBinding r2) {
            r0.checkPendingRestoreHeader(r1, r2)
            return
    }

    public static final /* synthetic */ void access$createAndAssignMotionManager(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, android.view.TextureView r1, java.lang.String r2, java.lang.String r3) {
            r0.createAndAssignMotionManager(r1, r2, r3)
            return
    }

    public static final /* synthetic */ p297o7.A access$getCallbacks$p(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0) {
            o7.A r0 = r0.callbacks
            return r0
    }

    public static final /* synthetic */ p089e.i access$getContext$p(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0) {
            e.i r0 = r0.context
            return r0
    }

    public static final /* synthetic */ android.view.animation.PathInterpolator access$getHEADER_ANIMATION_INTERPOLATOR$cp() {
            android.view.animation.PathInterpolator r0 = com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.HEADER_ANIMATION_INTERPOLATOR
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$getHeaderLiveImageUrls$p(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0) {
            androidx.lifecycle.MutableLiveData<java.lang.String[]> r0 = r0.headerLiveImageUrls
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.TAG
            return r0
    }

    public static final /* synthetic */ void access$setPlaybackButtonsState(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, android.view.View r1, android.view.View r2, boolean r3) {
            r0.setPlaybackButtonsState(r1, r2, r3)
            return
    }

    private final void addBottomLoadingModel() {
            r2 = this;
            com.apple.android.music.P r0 = new com.apple.android.music.P
            r0.<init>()
            java.lang.String r1 = "loading_more_items_from_pages"
            r0.p(r1)
            r2.add(r0)
            return
    }

    private final void addExtraSection(java.lang.String r17, com.apple.android.music.mediaapi.models.internals.Relationship r18, com.apple.android.music.mediaapi.models.Playlist r19, p258m7.j r20) {
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            r3 = r20
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r2.getEntities()
            r5 = 0
            if (r4 == 0) goto L16
            java.lang.Object r4 = p042bi.n.S(r4)
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
            goto L17
        L16:
            r4 = r5
        L17:
            com.apple.android.music.collection.mediaapi.controller.b r6 = r0.playlistPresenter
            boolean r6 = r6.f38571b
            r2.getTitle()
            if (r4 == 0) goto L23
            r4.getContentType()
        L23:
            boolean r6 = r0.showSeeAll(r2)
            com.apple.android.music.F0 r7 = new com.apple.android.music.F0
            r7.<init>()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "extra:header:"
            r8.<init>(r9)
            r8.append(r1)
            java.lang.String r8 = r8.toString()
            r7.p(r8)
            java.lang.String r8 = "collaborators"
            boolean r8 = kotlin.jvm.internal.l.c(r1, r8)
            if (r8 == 0) goto L53
            com.apple.android.music.AppleMusicApplication r8 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r8 = com.apple.android.music.AppleMusicApplication.a.a()
            r9 = 2132017997(0x7f14034d, float:1.9674288E38)
            java.lang.String r8 = r8.getString(r9)
            goto L57
        L53:
            java.lang.String r8 = r2.getTitle()
        L57:
            if (r6 == 0) goto L62
            ai.t r9 = p223ka.d.f62653a
            e.i r9 = r0.context
            android.text.SpannableString r8 = ka.d.a.j(r9, r8)
            goto L68
        L62:
            android.text.SpannableString r9 = new android.text.SpannableString
            r9.<init>(r8)
            r8 = r9
        L68:
            r7.O(r8)
            r8 = 0
            r7.N(r8)
            float r9 = r3.f65159a
            java.lang.Float r9 = java.lang.Float.valueOf(r9)
            r7.t()
            r7.f37977Q = r9
            r7.t()
            java.lang.Integer r9 = r3.f65162d
            r7.f37979U = r9
            int r3 = r3.f65161c
            java.lang.Integer r10 = java.lang.Integer.valueOf(r3)
            r7.t()
            r7.f37980V = r10
            boolean r10 = r0.isDarkArtwork()
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            r7.t()
            r7.f37978T = r10
            if (r6 == 0) goto La3
            o7.U r6 = new o7.U
            r10 = r19
            r6.<init>(r1, r10, r0, r2)
            goto La4
        La3:
            r6 = r5
        La4:
            r7.t()
            if (r6 != 0) goto Lac
            r7.f37981W = r5
            goto Lb3
        Lac:
            com.airbnb.epoxy.q0 r10 = new com.airbnb.epoxy.q0
            r10.<init>(r6)
            r7.f37981W = r10
        Lb3:
            r0.add(r7)
            c8.a r6 = new c8.a
            r6.<init>()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r10 = "extra:carousel:"
            r7.<init>(r10)
            r7.append(r1)
            java.lang.String r1 = r7.toString()
            r6.p(r1)
            if (r4 == 0) goto Lf3
            int r1 = r4.getContentType()
            r7 = 6
            if (r1 == r7) goto Led
            int r1 = r4.getContentType()
            r7 = 37
            if (r1 == r7) goto Led
            int r1 = r4.getContentType()
            r4 = 52
            if (r1 != r4) goto Le6
            goto Led
        Le6:
            int r1 = r0.STANDARD_SWOOSH_ITEMS_COLUMN_COUNT
            float r1 = (float) r1
            r6.G(r1)
            goto Lf3
        Led:
            int r1 = r0.PROFILE_SWOOSH_ITEMS_COLUMN_COUNT
            float r1 = (float) r1
            r6.G(r1)
        Lf3:
            int r1 = r0.peek
            r6.L(r1)
            com.airbnb.epoxy.Carousel$b r10 = new com.airbnb.epoxy.Carousel$b
            int r11 = r0.endSpacing
            e.i r1 = r0.context
            android.content.res.Resources r1 = r1.getResources()
            r4 = 2131166668(0x7f0705cc, float:1.7947588E38)
            int r12 = r1.getDimensionPixelSize(r4)
            int r13 = r0.endSpacing
            e.i r1 = r0.context
            android.content.res.Resources r1 = r1.getResources()
            r4 = 2131165488(0x7f070130, float:1.7945195E38)
            int r14 = r1.getDimensionPixelSize(r4)
            int r15 = r0.itemSpacing
            r10.<init>(r11, r12, r13, r14, r15)
            r6.K(r10)
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r2.getEntities()
            r6.t()
            r6.f36609L = r3
            if (r1 == 0) goto L246
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            int r3 = r1.length
        L131:
            if (r8 >= r3) goto L243
            r4 = r1[r8]
            com.apple.android.music.mediaapi.models.internals.Attributes r7 = r4.getAttributes()
            if (r7 == 0) goto L239
            boolean r7 = r4 instanceof com.apple.android.music.mediaapi.models.SocialProfile
            if (r7 == 0) goto L1b6
            com.apple.android.music.C1 r7 = new com.apple.android.music.C1
            r7.<init>()
            java.lang.String r10 = r4.getId()
            if (r10 != 0) goto L151
            r10 = r4
            com.apple.android.music.mediaapi.models.SocialProfile r10 = (com.apple.android.music.mediaapi.models.SocialProfile) r10
            java.lang.String r10 = r10.getTitle()
        L151:
            r7.p(r10)
            java.lang.String r10 = r4.getArtworkBGColor()
            r7.t()
            r7.f37932x = r10
            r10 = r4
            com.apple.android.music.mediaapi.models.SocialProfile r10 = (com.apple.android.music.mediaapi.models.SocialProfile) r10
            int r11 = r10.getContentType()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            r7.t()
            r7.f37927Q = r11
            java.lang.String r11 = r4.getImageUrl()
            r7.t()
            r7.l = r11
            com.apple.android.music.i0 r11 = com.apple.android.music.EnumC3607i0.CIRCLE
            r7.t()
            r7.f37924H = r11
            float r11 = r4.getImageAspectRatio()
            r7.t()
            r7.f37928T = r11
            java.lang.String r11 = r10.getTitle()
            r7.t()
            r7.f37925L = r11
            java.lang.String r10 = r10.getSubtitle()
            r7.t()
            r7.f37926M = r10
            boolean r10 = r0.isDarkArtwork()
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            r7.t()
            r7.f37929U = r10
            r7.t()
            r7.f37930V = r9
            J3.u r10 = new J3.u
            r10.<init>(r0, r4)
            r7.t()
            r7.f37931k = r10
            goto L23a
        L1b6:
            com.apple.android.music.v1 r7 = new com.apple.android.music.v1
            r7.<init>()
            java.lang.String r10 = r4.getId()
            if (r10 != 0) goto L1c5
            java.lang.String r10 = r4.getTitle()
        L1c5:
            r7.p(r10)
            java.lang.String r10 = r4.getArtworkBGColor()
            r7.t()
            r7.f51508H = r10
            int r10 = r4.getContentType()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r7.t()
            r7.f51514V = r10
            java.lang.String r10 = r4.getImageUrl()
            r7.t()
            r7.f51525y = r10
            com.apple.android.music.i0 r10 = com.apple.android.music.EnumC3607i0.CIRCLE
            r7.t()
            r7.f51510M = r10
            float r10 = r4.getImageAspectRatio()
            r7.t()
            r7.f51515W = r10
            java.lang.String r10 = r4.getTitle()
            r7.t()
            r7.f51511Q = r10
            boolean r10 = r4.isExplicit()
            r7.t()
            r7.f51517Y = r10
            boolean r10 = com.apple.android.music.collection.mediaapi.controller.b.c.g(r4)
            r7.t()
            r7.f51518Z = r10
            java.lang.String r10 = r4.getSubtitle()
            r7.t()
            r7.f51512T = r10
            boolean r10 = r0.isDarkArtwork()
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            r7.t()
            r7.f51521c0 = r10
            r7.t()
            r7.f51522d0 = r9
            Ea.l r10 = new Ea.l
            r11 = 3
            r10.<init>(r0, r11, r4)
            r7.t()
            r7.f51523k = r10
            goto L23a
        L239:
            r7 = r5
        L23a:
            if (r7 == 0) goto L23f
            r2.add(r7)
        L23f:
            int r8 = r8 + 1
            goto L131
        L243:
            r6.F(r2)
        L246:
            r0.add(r6)
            return
    }

    private static final void addExtraSection$lambda$126$lambda$125(java.lang.String r2, com.apple.android.music.mediaapi.models.Playlist r3, com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r4, com.apple.android.music.mediaapi.models.internals.Relationship r5, com.apple.android.music.F0 r6, com.airbnb.epoxy.AbstractC3235l.a r7, android.view.View r8, int r9) {
            java.lang.String r6 = "collaborators"
            boolean r6 = kotlin.jvm.internal.l.c(r2, r6)
            if (r6 == 0) goto L2c
            boolean r6 = r3.hasValidCollaboration()
            if (r6 == 0) goto L2c
            o7.E r4 = r4.playlistPageViewController
            android.os.Bundle r6 = A.b.b(r8)
            java.lang.Long r3 = r3.getPersistentId()
            if (r3 == 0) goto L1f
            long r0 = r3.longValue()
            goto L21
        L1f:
            r0 = 0
        L21:
            java.lang.String r3 = "collabroom_playlist_pid"
            r6.putLong(r3, r0)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            r4.B0(r5, r8, r2, r6)
            return
        L2c:
            o7.E r3 = r4.playlistPageViewController
            kotlin.jvm.internal.l.d(r8)
            r4 = 0
            r3.B0(r5, r8, r2, r4)
            return
    }

    private static final void addExtraSection$lambda$137$lambda$136$lambda$135$lambda$130(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.C1 r3, com.airbnb.epoxy.AbstractC3235l.a r4, int r5) {
            r3 = 0
            if (r4 == 0) goto L6
            androidx.databinding.ViewDataBinding r4 = r4.f37500a
            goto L7
        L6:
            r4 = r3
        L7:
            boolean r0 = r4 instanceof p338q8.AbstractC5848cf
            if (r0 == 0) goto Le
            r3 = r4
            q8.cf r3 = (p338q8.AbstractC5848cf) r3
        Le:
            if (r3 == 0) goto L23
            com.apple.android.music.search.fragments.viewpager.E r4 = new com.apple.android.music.search.fragments.viewpager.E
            r0 = 1
            r4.<init>(r1, r2, r5, r0)
            androidx.constraintlayout.widget.ConstraintLayout r3 = r3.f72067b0
            r3.setOnClickListener(r4)
            o7.T r4 = new o7.T
            r4.<init>(r5, r1, r2)
            r3.setOnLongClickListener(r4)
        L23:
            return
    }

    private static final void addExtraSection$lambda$137$lambda$136$lambda$135$lambda$130$lambda$129$lambda$127(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, android.view.View r4) {
            o7.E r1 = r1.playlistPageViewController
            kotlin.jvm.internal.l.d(r4)
            r0 = 0
            r1.j(r2, r4, r3, r0)
            return
    }

    private static final boolean addExtraSection$lambda$137$lambda$136$lambda$135$lambda$130$lambda$129$lambda$128(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, android.view.View r4) {
            o7.E r1 = r1.playlistPageViewController
            kotlin.jvm.internal.l.d(r4)
            r0 = 0
            boolean r1 = r1.q(r2, r4, r3, r0)
            return r1
    }

    private static final void addExtraSection$lambda$137$lambda$136$lambda$135$lambda$134(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.v1 r3, com.airbnb.epoxy.AbstractC3235l.a r4, int r5) {
            r3 = 0
            if (r4 == 0) goto L6
            androidx.databinding.ViewDataBinding r4 = r4.f37500a
            goto L7
        L6:
            r4 = r3
        L7:
            boolean r0 = r4 instanceof p338q8.Me
            if (r0 == 0) goto Le
            r3 = r4
            q8.Me r3 = (p338q8.Me) r3
        Le:
            if (r3 == 0) goto L23
            fb.b r4 = new fb.b
            r0 = 1
            r4.<init>(r1, r2, r5, r0)
            androidx.constraintlayout.widget.ConstraintLayout r3 = r3.f70586c0
            r3.setOnClickListener(r4)
            o7.n0 r4 = new o7.n0
            r4.<init>(r5, r1, r2)
            r3.setOnLongClickListener(r4)
        L23:
            return
    }

    private static final void addExtraSection$lambda$137$lambda$136$lambda$135$lambda$134$lambda$133$lambda$131(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, android.view.View r4) {
            o7.E r1 = r1.playlistPageViewController
            kotlin.jvm.internal.l.d(r4)
            r0 = 0
            r1.j(r2, r4, r3, r0)
            return
    }

    private static final boolean addExtraSection$lambda$137$lambda$136$lambda$135$lambda$134$lambda$133$lambda$132(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, android.view.View r4) {
            o7.E r1 = r1.playlistPageViewController
            kotlin.jvm.internal.l.d(r4)
            r0 = 0
            boolean r1 = r1.q(r2, r4, r3, r0)
            return r1
    }

    private final void addFooterModel(java.util.List<? extends com.airbnb.epoxy.AbstractC3245w<?>> r18, com.apple.android.music.mediaapi.models.Playlist r19, boolean r20) {
            r17 = this;
            r0 = r17
            r1 = r19
            r2 = 2
            r3 = 0
            r4 = 1
            java.util.Map r5 = r1.getRelationships()
            if (r5 == 0) goto L1f
            java.lang.String r6 = "tracks"
            java.lang.Object r5 = r5.get(r6)
            com.apple.android.music.mediaapi.models.internals.Relationship r5 = (com.apple.android.music.mediaapi.models.internals.Relationship) r5
            if (r5 == 0) goto L1f
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r5.getEntities()
            if (r5 == 0) goto L1f
            int r5 = r5.length
            goto L23
        L1f:
            int r5 = r18.size()
        L23:
            long r6 = r0.getPlaylistDurationInMillis()
            com.apple.android.music.collection.mediaapi.controller.b r8 = r0.playlistPresenter
            java.lang.String r5 = r8.c(r5, r6)
            r6 = r18
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            java.lang.String r7 = "id: "
            java.lang.String r8 = "name: "
            if (r6 != 0) goto L7d
            com.apple.android.music.L0 r6 = new com.apple.android.music.L0
            r6.<init>()
            java.lang.String r9 = r1.getTitle()
            java.lang.String r9 = A.b.e(r8, r9)
            java.lang.String r10 = r1.getId()
            java.lang.String r10 = A.b.e(r7, r10)
            java.lang.CharSequence[] r11 = new java.lang.CharSequence[r2]
            r11[r3] = r9
            r11[r4] = r10
            java.lang.String r9 = "footer"
            r6.q(r9, r11)
            r6.t()
            r6.f38077x = r5
            boolean r5 = r0.isDarkArtwork()
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            r6.t()
            r6.f38076k = r5
            int r5 = r0.getArtworkBGColor()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r6.t()
            r6.l = r5
            r0.add(r6)
        L7d:
            boolean r5 = r0.isUserPlaylistAndEditable
            r6 = 0
            if (r5 == 0) goto L1ed
            java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r5 = r0.suggestedItems
            java.util.Collection r5 = (java.util.Collection) r5
            if (r5 == 0) goto L1ed
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L90
            goto L1ed
        L90:
            com.apple.android.music.q1 r5 = new com.apple.android.music.q1
            r5.<init>()
            java.lang.String r9 = r1.getTitle()
            java.lang.String r8 = A.b.e(r8, r9)
            java.lang.String r9 = r1.getId()
            java.lang.String r7 = A.b.e(r7, r9)
            java.lang.CharSequence[] r2 = new java.lang.CharSequence[r2]
            r2[r3] = r8
            r2[r4] = r7
            java.lang.String r7 = "suggested Songs"
            r5.q(r7, r2)
            boolean r2 = r0.isDarkArtwork()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r5.t()
            r5.l = r2
            int r2 = r0.getArtworkBGColor()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r5.t()
            r5.f47980x = r2
            J4.j1 r2 = new J4.j1
            r2.<init>(r0)
            r5.t()
            r5.f47979k = r2
            r0.add(r5)
            r1.getTitle()
            java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r2 = r0.suggestedItems
            if (r2 == 0) goto L1c6
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
            r5 = r3
        Le5:
            boolean r7 = r2.hasNext()
            if (r7 == 0) goto L1c6
            java.lang.Object r7 = r2.next()
            int r8 = r5 + 1
            if (r5 < 0) goto L1c2
            com.apple.android.music.mediaapi.models.MediaEntity r7 = (com.apple.android.music.mediaapi.models.MediaEntity) r7
            com.apple.android.music.mediaapi.models.internals.Attributes r9 = r7.getAttributes()
            if (r9 != 0) goto L100
            r7.getId()
            goto L1bf
        L100:
            ai.t r9 = p223ka.d.f62653a
            com.apple.android.music.mediaapi.models.internals.Attributes r9 = r7.getAttributes()
            if (r9 == 0) goto L10e
            java.lang.String r9 = r9.getArtistName()
            if (r9 != 0) goto L110
        L10e:
            java.lang.String r9 = ""
        L110:
            com.apple.android.music.Q0 r10 = new com.apple.android.music.Q0
            r10.<init>()
            java.lang.String r11 = r7.getId()
            r10.p(r11)
            java.lang.String r11 = r7.getTitle()
            r10.t()
            r10.f38161L = r11
            r10.t()
            r10.f38162M = r9
            java.lang.String r9 = r7.getImageUrl()
            r10.t()
            r10.l = r9
            java.lang.String r9 = r7.getArtworkBGColor()
            r10.t()
            r10.f38169x = r9
            int r9 = r0.getArtworkBGColor()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r10.t()
            r10.f38170y = r9
            int r9 = r7.getContentType()
            r10.t()
            r10.f38163Q = r9
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            r10.t()
            r10.f38164T = r9
            boolean r9 = r7.isExplicit()
            r10.t()
            r10.f38167W = r9
            com.apple.android.music.mediaapi.models.internals.Attributes r9 = r7.getAttributes()
            if (r9 == 0) goto L173
            java.lang.Boolean r9 = r9.isPreviewPlaying()
            java.lang.Boolean r11 = java.lang.Boolean.TRUE
            boolean r9 = kotlin.jvm.internal.l.c(r9, r11)
            goto L174
        L173:
            r9 = r3
        L174:
            r10.t()
            r10.f38165U = r9
            com.apple.android.music.mediaapi.models.internals.Attributes r9 = r7.getAttributes()
            if (r9 == 0) goto L18a
            java.lang.Float r9 = r9.getPreviewProgress()
            if (r9 == 0) goto L18a
            float r9 = r9.floatValue()
            goto L18b
        L18a:
            r9 = 0
        L18b:
            r10.t()
            r10.f38166V = r9
            o7.A r9 = r0.callbacks
            com.apple.android.music.collection.mediaapi.viewmodel.g r9 = r9.j()
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData r9 = r9.getSuggestedSongsImpressionData()
            if (r9 == 0) goto L1a5
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData$SuggestedSongsSourceName r11 = com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName.SUGGESTED
            java.lang.String r11 = r11.getTitle()
            r9.addOfferedSuggestion(r7, r4, r3, r11)
        L1a5:
            boolean r9 = r0.isDarkArtwork()
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r9)
            r10.t()
            r10.f38160H = r9
            o7.q0 r9 = new o7.q0
            r9.<init>(r0, r7, r5, r1)
            r10.t()
            r10.f38168k = r9
            r0.add(r10)
        L1bf:
            r5 = r8
            goto Le5
        L1c2:
            p042bi.o.z()
            throw r6
        L1c6:
            com.apple.android.music.p1 r2 = new com.apple.android.music.p1
            r2.<init>()
            java.lang.String r5 = "suggestedSongsBottomBackground"
            r2.p(r5)
            boolean r5 = r0.isDarkArtwork()
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            r2.t()
            r2.f45700k = r5
            int r5 = r0.getArtworkBGColor()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r2.t()
            r2.l = r5
            r0.add(r2)
        L1ed:
            java.util.Map r2 = r1.getViews()
            if (r2 == 0) goto L350
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L1fb
            goto L350
        L1fb:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Map r5 = r1.getViews()
            if (r5 == 0) goto L24e
            java.lang.String r7 = r0.contributors
            boolean r5 = r5.containsKey(r7)
            if (r5 != r4) goto L24e
            com.apple.android.music.mediaapi.models.internals.Meta r5 = r1.getMeta()
            if (r5 == 0) goto L24e
            com.apple.android.music.mediaapi.models.internals.Views r5 = r5.getViews()
            if (r5 == 0) goto L24e
            java.lang.String[] r5 = r5.getOrder()
            if (r5 == 0) goto L24e
            java.lang.String r7 = r0.contributors
            boolean r5 = p042bi.n.N(r5, r7)
            if (r5 != 0) goto L24e
            java.util.Map r5 = r1.getViews()
            if (r5 == 0) goto L237
            java.lang.String r7 = r0.contributors
            java.lang.Object r5 = r5.get(r7)
            com.apple.android.music.mediaapi.models.internals.Relationship r5 = (com.apple.android.music.mediaapi.models.internals.Relationship) r5
            goto L238
        L237:
            r5 = r6
        L238:
            if (r5 == 0) goto L24e
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r5.getEntities()
            if (r7 == 0) goto L24e
            int r7 = r7.length
            if (r7 != 0) goto L244
            goto L24e
        L244:
            java.lang.String r7 = r0.contributors
            kotlin.Pair r8 = new kotlin.Pair
            r8.<init>(r7, r5)
            r2.add(r8)
        L24e:
            com.apple.android.music.mediaapi.models.internals.Meta r5 = r1.getMeta()
            if (r5 == 0) goto L289
            com.apple.android.music.mediaapi.models.internals.Views r5 = r5.getViews()
            if (r5 == 0) goto L289
            java.lang.String[] r5 = r5.getOrder()
            if (r5 == 0) goto L289
            int r7 = r5.length
            r8 = r3
        L262:
            if (r8 >= r7) goto L289
            r9 = r5[r8]
            java.util.Map r10 = r1.getViews()
            if (r10 == 0) goto L287
            java.lang.Object r10 = r10.get(r9)
            com.apple.android.music.mediaapi.models.internals.Relationship r10 = (com.apple.android.music.mediaapi.models.internals.Relationship) r10
            if (r10 != 0) goto L275
            goto L287
        L275:
            com.apple.android.music.mediaapi.models.MediaEntity[] r11 = r10.getEntities()
            if (r11 == 0) goto L287
            int r11 = r11.length
            if (r11 != 0) goto L27f
            goto L287
        L27f:
            kotlin.Pair r11 = new kotlin.Pair
            r11.<init>(r9, r10)
            r2.add(r11)
        L287:
            int r8 = r8 + r4
            goto L262
        L289:
            java.util.Iterator r5 = r2.iterator()
            r7 = r3
        L28e:
            boolean r8 = r5.hasNext()
            if (r8 == 0) goto L350
            java.lang.Object r8 = r5.next()
            int r9 = r7 + 1
            if (r7 < 0) goto L34a
            kotlin.Pair r8 = (kotlin.Pair) r8
            java.lang.Object r10 = r8.component1()
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r8 = r8.component2()
            com.apple.android.music.mediaapi.models.internals.Relationship r8 = (com.apple.android.music.mediaapi.models.internals.Relationship) r8
            e.i r11 = r0.context
            com.apple.android.music.collection.mediaapi.controller.b r12 = r0.playlistPresenter
            boolean r12 = r12.f38571b
            int r13 = r0.getArtworkBGColor()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r13)
            if (r12 == 0) goto L2bc
        L2ba:
            r15 = r3
            goto L2bf
        L2bc:
            if (r7 != 0) goto L2ba
            r15 = r4
        L2bf:
            if (r12 == 0) goto L2c3
            r12 = r6
            goto L2c5
        L2c3:
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
        L2c5:
            if (r15 == 0) goto L2d3
            android.content.res.Resources r11 = r11.getResources()
            r3 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r3 = r11.getDimension(r3)
            goto L2de
        L2d3:
            android.content.res.Resources r3 = r11.getResources()
            r11 = 2131166627(0x7f0705a3, float:1.7947505E38)
            float r3 = r3.getDimension(r11)
        L2de:
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            boolean r16 = kotlin.jvm.internal.l.c(r12, r11)
            if (r16 == 0) goto L2f2
            r4 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r18 = r6
            r6 = 1025758986(0x3d23d70a, float:0.04)
            int r4 = com.apple.android.music.utils.F.l(r6, r13, r4)
            goto L2f5
        L2f2:
            r18 = r6
            r4 = 0
        L2f5:
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            boolean r6 = kotlin.jvm.internal.l.c(r12, r6)
            if (r6 != 0) goto L30f
            boolean r6 = kotlin.jvm.internal.l.c(r12, r11)
            if (r6 == 0) goto L304
            goto L30f
        L304:
            if (r12 != 0) goto L309
            r14 = r18
            goto L30f
        L309:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L30f:
            m7.j r6 = new m7.j
            r6.<init>(r3, r15, r4, r14)
            if (r15 == 0) goto L335
            com.apple.android.music.I1 r3 = new com.apple.android.music.I1
            r3.<init>()
            java.lang.String r11 = "relatedContentSpacer"
            r3.p(r11)
            e.i r11 = r0.context
            android.content.res.Resources r11 = r11.getResources()
            r12 = 2131166148(0x7f0703c4, float:1.7946533E38)
            float r11 = r11.getDimension(r12)
            r3.t()
            r3.f38021k = r11
            r0.add(r3)
        L335:
            r0.addExtraSection(r10, r8, r1, r6)
            int r3 = p042bi.o.s(r2)
            if (r7 != r3) goto L343
            com.apple.android.music.viewmodel.FloatingElementsViewModel r3 = r0.floatingElementsViewModel
            r3.setContainerBottomGradientOverlayColor(r4)
        L343:
            r6 = r18
            r7 = r9
            r3 = 0
            r4 = 1
            goto L28e
        L34a:
            r18 = r6
            p042bi.o.z()
            throw r18
        L350:
            return
    }

    private static final void addFooterModel$lambda$111$lambda$110(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.apple.android.music.q1 r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            androidx.databinding.ViewDataBinding r1 = r2.f37500a
            boolean r2 = r1 instanceof p338q8.AbstractC6067pe
            if (r2 == 0) goto L9
            q8.pe r1 = (p338q8.AbstractC6067pe) r1
            goto La
        L9:
            r1 = 0
        La:
            if (r1 == 0) goto L19
            com.apple.android.music.common.views.TintableImageView r1 = r1.f73222a0
            if (r1 == 0) goto L19
            com.apple.android.music.collection.mediaapi.fragment.r r2 = new com.apple.android.music.collection.mediaapi.fragment.r
            r3 = 1
            r2.<init>(r0, r3)
            r1.setOnClickListener(r2)
        L19:
            return
    }

    private static final void addFooterModel$lambda$111$lambda$110$lambda$109$lambda$108(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r7, android.view.View r8) {
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$b r8 = r7.addMusicCallback
            r8.k0()
            e.i r0 = r7.context
            com.apple.android.music.metrics.b r7 = com.apple.android.music.metrics.b.INSTANCE
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.REFRESH
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.lang.String r7 = r1.getTargetName()
            r8 = 0
            r3 = 0
            r4 = r3
            java.lang.String r3 = "refreshSelectedSongs"
            java.util.HashMap r7 = com.apple.android.music.metrics.b.e(r3, r4, r7, r8)
            r5.add(r7)
            r7 = 1
            java.lang.String r8 = "Shelf"
            java.lang.String r4 = "Suggested Songs"
            java.util.HashMap r7 = com.apple.android.music.metrics.b.e(r3, r7, r8, r4)
            r5.add(r7)
            r6 = 0
            r4 = 0
            com.apple.android.music.metrics.b.t(r0, r1, r2, r3, r4, r5, r6)
            return
    }

    private static final void addFooterModel$lambda$118$lambda$117$lambda$116(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r6, com.apple.android.music.mediaapi.models.MediaEntity r7, int r8, com.apple.android.music.mediaapi.models.Playlist r9, com.apple.android.music.Q0 r10, com.airbnb.epoxy.AbstractC3235l.a r11, int r12) {
            r10 = 0
            if (r11 == 0) goto L6
            androidx.databinding.ViewDataBinding r11 = r11.f37500a
            goto L7
        L6:
            r11 = r10
        L7:
            boolean r0 = r11 instanceof p338q8.Qb
            if (r0 == 0) goto Le
            r10 = r11
            q8.Qb r10 = (p338q8.Qb) r10
        Le:
            r5 = r10
            if (r5 == 0) goto L32
            o7.o0 r0 = new o7.o0
            r1 = r6
            r2 = r7
            r3 = r8
            r4 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            com.apple.android.music.common.views.CustomCheckBox r6 = r5.f70927Z
            r6.setOnCheckedChangeListener(r0)
            o7.p0 r6 = new o7.p0
            r6.<init>(r12, r1, r2)
            android.view.View r7 = r5.f30564d
            r7.setOnLongClickListener(r6)
            com.apple.android.music.common.views.h0 r6 = new com.apple.android.music.common.views.h0
            r8 = 1
            r6.<init>(r1, r8, r2)
            r7.setOnClickListener(r6)
        L32:
            return
    }

    private static final void addFooterModel$lambda$118$lambda$117$lambda$116$lambda$115$lambda$112(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, com.apple.android.music.mediaapi.models.Playlist r4, p338q8.Qb r5, android.widget.CompoundButton r6, boolean r7) {
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.l.g(r6, r0)
            if (r7 == 0) goto L37
            com.apple.android.medialibrary.library.MediaLibrary r6 = com.apple.android.medialibrary.library.a.d0()
            if (r6 == 0) goto L2e
            com.apple.android.medialibrary.library.a r6 = (com.apple.android.medialibrary.library.a) r6
            boolean r6 = r6.isReady()
            r7 = 1
            if (r6 != r7) goto L2e
            o7.A r5 = r1.callbacks
            r5.f(r2, r3)
            e.i r1 = r1.context
            r3 = 0
            com.apple.android.music.model.CollectionItemView r2 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r2, r3, r7, r3)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.ADD
            java.lang.String r4 = r4.getId()
            java.lang.String r5 = "Suggested"
            com.apple.android.music.metrics.b.R(r1, r2, r5, r3, r4)
            return
        L2e:
            com.apple.android.music.common.views.CustomCheckBox r2 = r5.f70927Z
            r3 = 0
            r2.setChecked(r3)
            r1.postError()
        L37:
            return
    }

    private static final boolean addFooterModel$lambda$118$lambda$117$lambda$116$lambda$115$lambda$113(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, android.view.View r4) {
            o7.E r1 = r1.playlistPageViewController
            kotlin.jvm.internal.l.d(r4)
            r0 = 0
            boolean r1 = r1.q(r2, r4, r3, r0)
            return r1
    }

    private static final void addFooterModel$lambda$118$lambda$117$lambda$116$lambda$115$lambda$114(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r4, com.apple.android.music.mediaapi.models.MediaEntity r5, android.view.View r6) {
            com.apple.android.music.mediaapi.models.MediaEntity r6 = r4.currentlyPreviewingSuggestedItem
            boolean r6 = kotlin.jvm.internal.l.c(r6, r5)
            r0 = 0
            if (r6 != 0) goto L30
            com.apple.android.music.mediaapi.models.MediaEntity r6 = r4.currentlyPreviewingSuggestedItem
            if (r6 == 0) goto L1e
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r6.getAttributes()
            if (r6 == 0) goto L1e
            java.lang.Boolean r6 = r6.isPreviewPlaying()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r6 = kotlin.jvm.internal.l.c(r6, r1)
            goto L1f
        L1e:
            r6 = r0
        L1f:
            if (r6 == 0) goto L30
            com.apple.android.music.mediaapi.models.MediaEntity r6 = r4.currentlyPreviewingSuggestedItem
            if (r6 == 0) goto L30
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r6.getAttributes()
            if (r6 == 0) goto L30
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r6.setPreviewPlaying(r1)
        L30:
            o7.A r6 = r4.callbacks
            r6.k(r5)
            e.i r6 = r4.context
            r1 = 0
            r2 = 1
            com.apple.android.music.model.CollectionItemView r2 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r5, r1, r2, r1)
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r5.getAttributes()
            if (r3 == 0) goto L4d
            java.lang.Boolean r0 = r3.isPreviewPlaying()
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.l.c(r0, r3)
        L4d:
            if (r0 == 0) goto L52
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.PREVIEW
            goto L54
        L52:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.PAUSE
        L54:
            java.lang.String r3 = "Suggested"
            com.apple.android.music.metrics.b.R(r6, r2, r3, r0, r1)
            r4.currentlyPreviewingSuggestedItem = r5
            r4.requestModelBuild()
            return
    }

    private final com.airbnb.epoxy.AbstractC3235l addHeaderModel(com.apple.android.music.mediaapi.models.Playlist r20) {
            r19 = this;
            r1 = r19
            r3 = r20
            r0 = 0
            r9 = 1
            com.apple.android.music.collection.mediaapi.controller.b r2 = r1.playlistPresenter
            boolean r2 = r2.f38571b
            java.lang.String r10 = "Header"
            java.lang.String r11 = "tracks"
            r12 = 0
            if (r2 == 0) goto L112
            com.apple.android.music.p r2 = new com.apple.android.music.p
            r2.<init>()
            r2.p(r10)
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r3.getAttributes()
            if (r4 == 0) goto L30
            java.lang.String r4 = r4.getName()
            if (r4 == 0) goto L30
            r5 = 63
            android.text.Spanned r4 = android.text.Html.fromHtml(r4, r5, r12, r12)
            java.lang.String r4 = r4.toString()
            goto L31
        L30:
            r4 = r12
        L31:
            r2.t()
            r2.f45691H = r4
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            r2.t()
            r2.f45695T = r4
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r3.getAttributes()
            if (r4 == 0) goto L48
            java.lang.String r4 = r4.getCuratorName()
            goto L49
        L48:
            r4 = r12
        L49:
            r2.t()
            r2.f45692L = r4
            com.apple.android.music.collection.mediaapi.controller.b r4 = r1.playlistPresenter
            r4.getClass()
            java.lang.String r4 = com.apple.android.music.collection.mediaapi.controller.b.k(r3, r9)
            com.apple.android.music.collection.mediaapi.controller.b r5 = r1.playlistPresenter
            r5.getClass()
            java.lang.String r5 = com.apple.android.music.collection.mediaapi.controller.b.j(r3, r9)
            androidx.lifecycle.MutableLiveData<java.lang.String[]> r6 = r1.headerLiveImageUrls
            r2.t()
            r2.f45697x = r6
            com.apple.android.music.model.CollectionItemView r6 = r3.toCollectionItemView(r12, r0)
            if (r4 == 0) goto L79
            androidx.lifecycle.MutableLiveData<java.lang.String[]> r6 = r1.headerLiveImageUrls
            java.lang.String[] r4 = new java.lang.String[]{r4}
            r6.postValue(r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            goto L91
        L79:
            java.lang.Long r4 = r3.getPersistentId()
            if (r4 == 0) goto L8f
            if (r6 == 0) goto L8f
            com.apple.android.music.model.extensions.DelegatingCollectionItemView r4 = new com.apple.android.music.model.extensions.DelegatingCollectionItemView
            androidx.lifecycle.MutableLiveData<java.lang.String[]> r7 = r1.headerLiveImageUrls
            r4.<init>(r6, r7, r9)
            com.apple.android.music.common.N r6 = com.apple.android.music.common.N.INSTANCE
            r6.w(r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
        L8f:
            kotlin.Unit r4 = kotlin.Unit.f62964a
        L91:
            if (r5 == 0) goto L9c
            int r4 = com.apple.android.music.utils.F.o(r5)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            goto L9d
        L9c:
            r4 = r12
        L9d:
            r2.t()
            r2.f45698y = r4
            java.util.Map r4 = r3.getRelationships()
            if (r4 == 0) goto Lb8
            java.lang.Object r4 = r4.get(r11)
            com.apple.android.music.mediaapi.models.internals.Relationship r4 = (com.apple.android.music.mediaapi.models.internals.Relationship) r4
            if (r4 == 0) goto Lb8
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.getEntities()
            if (r4 == 0) goto Lb8
            int r4 = r4.length
            goto Lb9
        Lb8:
            r4 = r0
        Lb9:
            e.i r5 = r1.context
            android.content.res.Resources r5 = r5.getResources()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            r7 = 2131886128(0x7f120030, float:1.9406826E38)
            java.lang.String r5 = r5.getQuantityString(r7, r4, r6)
            r2.t()
            r2.f45694Q = r5
            o7.A r5 = r1.callbacks
            com.apple.android.music.collection.mediaapi.viewmodel.g r5 = r5.j()
            java.util.Set r5 = r5.getSelectedItemIds()
            if (r5 == 0) goto Le4
            int r5 = r5.size()
            goto Le5
        Le4:
            r5 = r0
        Le5:
            o7.A r6 = r1.callbacks
            com.apple.android.music.collection.mediaapi.viewmodel.g r6 = r6.j()
            boolean r6 = r6.isContainerSelected()
            if (r6 != 0) goto Lfe
            o7.A r6 = r1.callbacks
            com.apple.android.music.collection.mediaapi.viewmodel.g r6 = r6.j()
            int r6 = r6.getFilteredOutItemCount()
            int r6 = r6 + r5
            if (r4 != r6) goto Lff
        Lfe:
            r0 = r9
        Lff:
            r2.t()
            r2.f45693M = r0
            o7.X r0 = new o7.X
            r0.<init>(r1, r3)
            r2.t()
            r2.f45696k = r0
            r1.add(r2)
            return r12
        L112:
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r3.getAttributes()
            if (r2 == 0) goto L11e
            java.lang.Integer r2 = r2.getAudioTraits()
            r13 = r2
            goto L11f
        L11e:
            r13 = r12
        L11f:
            com.apple.android.music.collection.mediaapi.controller.b r2 = r1.playlistPresenter
            boolean r2 = r2.o(r3)
            java.util.Map r4 = r3.getAllArtworkTokens()
            r3.toString()
            java.util.Objects.toString(r4)
            java.lang.String r14 = ""
            if (r2 == 0) goto L372
            com.apple.android.music.collection.mediaapi.controller.b r2 = r1.playlistPresenter
            r2.getClass()
            com.apple.android.music.mediaapi.models.internals.EditorialVideo r4 = com.apple.android.music.collection.mediaapi.controller.b.g(r3, r0)
            boolean r2 = p202ja.C5143u0.c()
            com.apple.android.music.collection.mediaapi.controller.b r5 = r1.playlistPresenter
            com.apple.android.music.model.ArtworkVariantType r5 = r5.d(r3)
            com.apple.android.music.collection.mediaapi.controller.b r6 = r1.playlistPresenter
            java.lang.String r6 = r6.f(r3)
            com.apple.android.music.collection.mediaapi.controller.b r7 = r1.playlistPresenter
            com.apple.android.music.model.ArtworkVariantType r8 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT
            java.lang.String r7 = r7.e(r3, r8, r4, r0)
            m7.f r8 = r1.getArtworkColorScheme()
            int r8 = r8.b()
            byte[] r15 = kk.b.f62957a
            java.lang.String r15 = java.lang.Integer.toHexString(r8)
            java.lang.String r8 = "toHexString(this)"
            kotlin.jvm.internal.l.f(r15, r8)
            if (r2 == 0) goto L17b
            if (r4 == 0) goto L171
            com.apple.android.music.mediaapi.models.internals.Artwork r8 = r4.getPreviewFrame()
            if (r8 != 0) goto L184
        L171:
            com.apple.android.music.collection.mediaapi.controller.b r8 = r1.playlistPresenter
            r8.getClass()
            com.apple.android.music.mediaapi.models.internals.Artwork r8 = com.apple.android.music.collection.mediaapi.controller.b.i(r3)
            goto L184
        L17b:
            com.apple.android.music.collection.mediaapi.controller.b r8 = r1.playlistPresenter
            r8.getClass()
            com.apple.android.music.mediaapi.models.internals.Artwork r8 = com.apple.android.music.collection.mediaapi.controller.b.i(r3)
        L184:
            r16 = r0
            if (r8 == 0) goto L199
            java.lang.String[] r0 = r8.getImageTraits()
            if (r0 == 0) goto L199
            java.lang.String r9 = "hasTitle"
            boolean r0 = p042bi.n.N(r0, r9)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            goto L19a
        L199:
            r0 = r12
        L19a:
            java.lang.String r2 = r1.getMotionAssetUrl(r5, r6, r4, r2)
            r6 = r7
            r7 = r2
            com.apple.android.music.collection.mediaapi.controller.b r2 = r1.playlistPresenter
            m7.f r5 = r1.getArtworkColorScheme()
            boolean r5 = r5.d()
            r18 = r8
            r8 = r5
            r5 = r18
            int r2 = r2.l(r3, r4, r5, r6, r7, r8)
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$g r4 = new com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$g
            r4.<init>(r1, r3)
            r4.p(r10)
            e.i r5 = r1.context
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$i r8 = new com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$i
            r8.<init>(r5)
            androidx.lifecycle.d0 r9 = new androidx.lifecycle.d0
            kotlin.jvm.internal.H r10 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.MainActivityViewModel> r12 = com.apple.android.music.common.MainActivityViewModel.class
            vi.d r10 = r10.b(r12)
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$j r12 = new com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$j
            r12.<init>(r5)
            r17 = r2
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$k r2 = new com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$k
            r2.<init>(r5)
            r9.<init>(r10, r12, r8, r2)
            com.apple.android.music.common.MainActivityViewModel r2 = addHeaderModel$lambda$28$lambda$11(r9)
            androidx.lifecycle.MutableLiveData r2 = r2.getLiveStatusBarHeight()
            r4.t()
            r4.f38056L = r2
            java.lang.String r2 = r3.getTitle()
            r4.t()
            r4.f38059T = r2
            boolean r2 = com.apple.android.music.collection.mediaapi.controller.b.c.g(r3)
            r4.t()
            r4.f38070e0 = r2
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r3.getAttributes()
            if (r2 == 0) goto L205
            java.lang.String r2 = r2.getCuratorName()
            goto L206
        L205:
            r2 = 0
        L206:
            r4.t()
            r4.f38060U = r2
            com.apple.android.music.collection.mediaapi.controller.b r2 = r1.playlistPresenter
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r3.getAttributes()
            if (r5 == 0) goto L218
            java.lang.String r5 = r5.getLastModifiedDate()
            goto L219
        L218:
            r5 = 0
        L219:
            r2.getClass()
            if (r5 == 0) goto L23c
            boolean r8 = Gj.A.Q(r5)
            if (r8 == 0) goto L225
            goto L23c
        L225:
            int r8 = com.apple.android.music.utils.J.f51137b     // Catch: java.time.format.DateTimeParseException -> L23c
            java.time.Instant r5 = java.time.Instant.parse(r5)     // Catch: java.time.format.DateTimeParseException -> L23c
            java.util.Date r5 = java.util.Date.from(r5)     // Catch: java.time.format.DateTimeParseException -> L23c
            kotlin.jvm.internal.l.d(r5)     // Catch: java.time.format.DateTimeParseException -> L23c
            android.content.Context r2 = r2.f38570a
            java.lang.String r2 = com.apple.android.music.utils.C4153i.k(r2, r5)
            if (r2 != 0) goto L23b
            goto L23c
        L23b:
            r14 = r2
        L23c:
            boolean r2 = Gj.A.Q(r14)
            if (r2 != 0) goto L247
            r4.t()
            r4.f38061V = r14
        L247:
            r4.t()
            r4.f38063X = r13
            com.apple.android.music.collection.mediaapi.controller.b r2 = r1.playlistPresenter
            boolean r2 = r2.f38571b
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r4.t()
            r4.f38064Y = r2
            java.util.Map r2 = r3.getRelationships()
            if (r2 == 0) goto L273
            java.lang.Object r2 = r2.get(r11)
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
            if (r2 == 0) goto L273
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r2.getEntities()
            if (r2 == 0) goto L273
            int r2 = r2.length
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L274
        L273:
            r2 = 0
        L274:
            o7.A r5 = r1.callbacks
            com.apple.android.music.collection.mediaapi.viewmodel.g r5 = r5.j()
            java.util.Set r5 = r5.getSelectedItemIds()
            if (r5 == 0) goto L285
            int r5 = r5.size()
            goto L287
        L285:
            r5 = r16
        L287:
            o7.A r8 = r1.callbacks
            com.apple.android.music.collection.mediaapi.viewmodel.g r8 = r8.j()
            int r8 = r8.getFilteredOutItemCount()
            com.apple.android.music.collection.mediaapi.controller.b r9 = r1.playlistPresenter
            boolean r9 = r9.f38571b
            if (r9 == 0) goto L2a3
            int r8 = r8 + r5
            if (r2 != 0) goto L29b
            goto L2a3
        L29b:
            int r2 = r2.intValue()
            if (r8 != r2) goto L2a3
            r2 = 1
            goto L2a5
        L2a3:
            r2 = r16
        L2a5:
            r4.t()
            r4.f38065Z = r2
            java.lang.String r2 = r1.getNotes()
            r4.t()
            r4.f38062W = r2
            boolean r2 = r1.isInSearchMode
            if (r2 == 0) goto L2bc
            m7.f r2 = r1.getColorScheme()
            goto L2c0
        L2bc:
            m7.f r2 = r1.getArtworkColorScheme()
        L2c0:
            int r5 = r2.b()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r4.t()
            r4.f38068c0 = r5
            boolean r2 = r2.d()
            r4.t()
            r4.f38066a0 = r2
            int r2 = com.apple.android.music.utils.F.o(r15)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r4.t()
            r4.f38069d0 = r2
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            r4.t()
            r4.f38067b0 = r0
            androidx.lifecycle.MutableLiveData<java.lang.String[]> r0 = r1.headerLiveImageUrls
            r4.t()
            r4.f38055H = r0
            if (r6 == 0) goto L302
            androidx.lifecycle.MutableLiveData<java.lang.String[]> r0 = r1.headerLiveImageUrls
            java.lang.String[] r2 = new java.lang.String[]{r6}
            r0.postValue(r2)
            kotlin.Unit r0 = kotlin.Unit.f62964a
        L302:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r17)
            r4.t()
            r4.f38071f0 = r0
            int r0 = r3.getContentType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.t()
            r4.f38058Q = r0
            if (r7 == 0) goto L323
            int r0 = r7.length()
            if (r0 != 0) goto L321
            goto L323
        L321:
            r2 = r7
            goto L324
        L323:
            r2 = 0
        L324:
            r4.t()
            r4.f38057M = r2
            boolean r0 = r1.isInSearchMode
            if (r0 != 0) goto L33d
            o7.A r0 = r1.callbacks
            com.apple.android.music.collection.mediaapi.viewmodel.g r0 = r0.j()
            com.apple.android.music.collection.mediaapi.viewmodel.b r0 = r0.getActionButtonState(r3)
            r4.t()
            r4.f38072g0 = r0
            goto L343
        L33d:
            r4.t()
            r0 = 0
            r4.f38072g0 = r0
        L343:
            M5.o r0 = new M5.o
            r0.<init>(r3, r1, r13)
            r4.t()
            r4.f38073k = r0
            H6.d r0 = new H6.d
            r2 = 4
            r0.<init>(r2)
            r4.t()
            r4.l = r0
            J3.x r0 = new J3.x
            r0.<init>()
            r4.t()
            r4.f38075y = r0
            I3.v r0 = new I3.v
            r2 = 10
            r0.<init>(r1, r2)
            r4.t()
            r4.f38074x = r0
            r1.add(r4)
            return r4
        L372:
            r16 = r0
            com.airbnb.epoxy.l r0 = r1.cachedHeader
            boolean r0 = r0 instanceof com.apple.android.music.L
            if (r0 == 0) goto L38b
            boolean r0 = r3.isUserCreatedPlaylist()
            if (r0 != 0) goto L38b
            com.airbnb.epoxy.l r0 = r1.cachedHeader
            r2 = 1
            com.airbnb.epoxy.w[] r2 = new com.airbnb.epoxy.AbstractC3245w[r2]
            r2[r16] = r0
            r1.add(r2)
            return r0
        L38b:
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$f r6 = new com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$f
            r6.<init>(r1, r3)
            r6.p(r10)
            java.lang.String r0 = r3.getTitle()
            r6.t()
            r6.f38032Q = r0
            boolean r0 = com.apple.android.music.collection.mediaapi.controller.b.c.g(r3)
            r6.t()
            r6.f38040a0 = r0
            java.lang.String r0 = r1.getSubtitle()
            r6.t()
            r6.f38033T = r0
            boolean r0 = r1.hasCollabData()
            if (r0 == 0) goto L3cd
            java.util.Map r0 = r3.getViews()
            if (r0 == 0) goto L3c3
            java.lang.String r2 = "collaborators"
            java.lang.Object r0 = r0.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            goto L3c4
        L3c3:
            r0 = 0
        L3c4:
            java.util.List r0 = r1.getProfileImageAttributes(r0)
            r6.t()
            r6.f38039Z = r0
        L3cd:
            com.apple.android.music.collection.mediaapi.controller.b r0 = r1.playlistPresenter
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r3.getAttributes()
            if (r2 == 0) goto L3da
            java.lang.String r2 = r2.getLastModifiedDate()
            goto L3db
        L3da:
            r2 = 0
        L3db:
            r0.getClass()
            if (r2 == 0) goto L3fc
            boolean r4 = Gj.A.Q(r2)
            if (r4 == 0) goto L3e7
            goto L3fc
        L3e7:
            int r4 = com.apple.android.music.utils.J.f51137b     // Catch: java.time.format.DateTimeParseException -> L3fc
            java.time.Instant r2 = java.time.Instant.parse(r2)     // Catch: java.time.format.DateTimeParseException -> L3fc
            java.util.Date r2 = java.util.Date.from(r2)     // Catch: java.time.format.DateTimeParseException -> L3fc
            kotlin.jvm.internal.l.d(r2)     // Catch: java.time.format.DateTimeParseException -> L3fc
            android.content.Context r0 = r0.f38570a
            java.lang.String r0 = com.apple.android.music.utils.C4153i.k(r0, r2)
            if (r0 != 0) goto L3fd
        L3fc:
            r0 = r14
        L3fd:
            boolean r2 = Gj.A.Q(r0)
            if (r2 != 0) goto L408
            r6.t()
            r6.f38034U = r0
        L408:
            r6.t()
            r6.f38038Y = r13
            com.apple.android.music.collection.mediaapi.controller.b r0 = r1.playlistPresenter
            boolean r0 = r0.f38571b
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r6.t()
            r6.f38036W = r0
            java.util.Map r0 = r3.getRelationships()
            if (r0 == 0) goto L434
            java.lang.Object r0 = r0.get(r11)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            if (r0 == 0) goto L434
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getEntities()
            if (r0 == 0) goto L434
            int r0 = r0.length
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L435
        L434:
            r0 = 0
        L435:
            o7.A r2 = r1.callbacks
            com.apple.android.music.collection.mediaapi.viewmodel.g r2 = r2.j()
            java.util.Set r2 = r2.getSelectedItemIds()
            if (r2 == 0) goto L446
            int r2 = r2.size()
            goto L448
        L446:
            r2 = r16
        L448:
            com.apple.android.music.collection.mediaapi.controller.b r4 = r1.playlistPresenter
            boolean r4 = r4.f38571b
            if (r4 == 0) goto L464
            o7.A r4 = r1.callbacks
            com.apple.android.music.collection.mediaapi.viewmodel.g r4 = r4.j()
            int r4 = r4.getFilteredOutItemCount()
            int r4 = r4 + r2
            if (r0 != 0) goto L45c
            goto L464
        L45c:
            int r0 = r0.intValue()
            if (r4 != r0) goto L464
            r0 = 1
            goto L466
        L464:
            r0 = r16
        L466:
            r6.t()
            r6.f38037X = r0
            java.lang.String r0 = r1.getNotes()
            r6.t()
            r6.f38035V = r0
            com.apple.android.music.collection.mediaapi.controller.b r0 = r1.playlistPresenter
            r0.getClass()
            r2 = 1
            com.apple.android.music.mediaapi.models.internals.EditorialVideo r0 = com.apple.android.music.collection.mediaapi.controller.b.g(r3, r2)
            com.apple.android.music.collection.mediaapi.controller.b r2 = r1.playlistPresenter
            com.apple.android.music.model.ArtworkVariantType r2 = r2.h(r3)
            com.apple.android.music.collection.mediaapi.controller.b r4 = r1.playlistPresenter
            java.lang.String r4 = r4.f(r3)
            boolean r5 = p202ja.C5143u0.c()
            java.lang.String r7 = r1.getMotionAssetUrl(r2, r4, r0, r5)
            java.lang.Long r8 = r3.getPersistentId()
            r9 = 0
            if (r8 == 0) goto L49f
            long r11 = r8.longValue()
            goto L4a0
        L49f:
            r11 = r9
        L4a0:
            java.lang.String r8 = com.apple.android.music.common.N.q(r11, r4, r2)
            java.lang.Long r11 = r3.getPersistentId()
            if (r11 == 0) goto L4ae
            long r9 = r11.longValue()
        L4ae:
            mb.a r11 = p080dc.d.a()
            e.i r12 = r1.context
            boolean r11 = r11.g(r12)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r3.getLibraryAttributes()
            if (r12 == 0) goto L4d1
            boolean r12 = r12.isDownloaded()
            r15 = 1
            if (r12 != r15) goto L4d1
            if (r11 != 0) goto L4d1
            boolean r11 = p179i7.a.i(r9)
            if (r11 == 0) goto L4d1
            r11 = r2
            r2 = r4
            r4 = 1
            goto L4d5
        L4d1:
            r11 = r2
            r2 = r4
            r4 = r16
        L4d5:
            if (r4 == 0) goto L4dc
            java.lang.String r8 = p179i7.a.f(r9)
            goto L4e6
        L4dc:
            if (r8 == 0) goto L4e5
            i7.j r9 = p179i7.j.INSTANCE
            java.lang.String r8 = r9.q(r8)
            goto L4e6
        L4e5:
            r8 = 0
        L4e6:
            r3.toString()
            java.util.Objects.toString(r11)
            if (r2 == 0) goto L523
            android.net.Uri r9 = android.net.Uri.parse(r2)
            r9.getScheme()
            java.lang.String r10 = r9.getScheme()
            if (r10 != 0) goto L4fd
            r10 = 1
            goto L4ff
        L4fd:
            r10 = r16
        L4ff:
            java.lang.String r11 = r9.getScheme()
            java.lang.String r12 = "file"
            boolean r11 = kotlin.jvm.internal.l.c(r11, r12)
            if (r11 == 0) goto L520
            java.io.File r11 = new java.io.File
            java.lang.String r9 = r9.getPath()
            if (r9 != 0) goto L514
            goto L515
        L514:
            r14 = r9
        L515:
            r11.<init>(r14)
            boolean r9 = r11.exists()
            if (r9 == 0) goto L520
            r9 = 1
            goto L526
        L520:
            r9 = r16
            goto L526
        L523:
            r9 = r16
            r10 = r9
        L526:
            if (r9 == 0) goto L52a
            r0 = r2
            goto L55c
        L52a:
            if (r10 == 0) goto L530
            if (r4 != 0) goto L530
            r0 = 0
            goto L55c
        L530:
            if (r4 == 0) goto L53d
            if (r8 == 0) goto L53d
            int r9 = r8.length()
            if (r9 != 0) goto L53b
            goto L53d
        L53b:
            r0 = r8
            goto L55c
        L53d:
            if (r5 == 0) goto L552
            if (r0 == 0) goto L547
            java.lang.String r0 = r0.getPreviewFrameImageUrl()
            if (r0 != 0) goto L55c
        L547:
            com.apple.android.music.collection.mediaapi.controller.b r0 = r1.playlistPresenter
            r0.getClass()
            r15 = 1
            java.lang.String r0 = com.apple.android.music.collection.mediaapi.controller.b.k(r3, r15)
            goto L55c
        L552:
            r15 = 1
            com.apple.android.music.collection.mediaapi.controller.b r0 = r1.playlistPresenter
            r0.getClass()
            java.lang.String r0 = com.apple.android.music.collection.mediaapi.controller.b.k(r3, r15)
        L55c:
            boolean r5 = r1.isDarkArtwork()
            r6.t()
            r6.f38041b0 = r5
            m7.f r5 = r1.getColorScheme()
            int r5 = r5.f65150j
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r6.t()
            r6.f38043d0 = r5
            androidx.lifecycle.MutableLiveData<java.lang.String[]> r5 = r1.headerLiveImageUrls
            r6.t()
            r6.f38046y = r5
            r8 = r16
            r5 = 0
            com.apple.android.music.model.CollectionItemView r8 = r3.toCollectionItemView(r5, r8)
            if (r0 == 0) goto L590
            androidx.lifecycle.MutableLiveData<java.lang.String[]> r5 = r1.headerLiveImageUrls
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r5.postValue(r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            goto L5ec
        L590:
            java.lang.Long r0 = r3.getPersistentId()
            if (r0 == 0) goto L5ea
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r3.getLibraryAttributes()
            boolean r5 = r0 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r5 == 0) goto L5a1
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r0 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r0
            goto L5a2
        L5a1:
            r0 = 0
        L5a2:
            if (r0 == 0) goto L5a9
            com.apple.android.music.model.CoverArtworkRecipe r0 = r0.getCoverArtworkRecipe()
            goto L5aa
        L5a9:
            r0 = 0
        L5aa:
            if (r0 == 0) goto L5b1
            java.lang.String r5 = r0.getVersion()
            goto L5b2
        L5b1:
            r5 = 0
        L5b2:
            if (r0 == 0) goto L5b9
            com.apple.android.music.model.ColorInfo r9 = r0.getColorInfo()
            goto L5ba
        L5b9:
            r9 = 0
        L5ba:
            java.lang.String r10 = "0.0"
            if (r5 == 0) goto L5cf
            if (r9 != 0) goto L5cf
            boolean r9 = r5.equals(r10)
            if (r9 == 0) goto L5c7
            goto L5cf
        L5c7:
            r0 = 2
            r5 = 0
            createArtworkRecipeCover$default(r1, r3, r5, r0, r5)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            goto L5ea
        L5cf:
            Nj.r0 r9 = r1.recipeCoverBitmapCreationJob
            if (r9 == 0) goto L5db
            boolean r9 = r9.isActive()
            r15 = 1
            if (r9 != r15) goto L5db
            goto L5e8
        L5db:
            if (r2 != 0) goto L5e8
            if (r5 == 0) goto L5e8
            boolean r5 = r5.equals(r10)
            if (r5 != 0) goto L5e8
            r1.createArtworkRecipeCover(r3, r0)
        L5e8:
            kotlin.Unit r0 = kotlin.Unit.f62964a
        L5ea:
            kotlin.Unit r0 = kotlin.Unit.f62964a
        L5ec:
            int r0 = r1.getArtworkBGColor()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6.t()
            r6.f38029H = r0
            r6.t()
            r6.f38030L = r7
            boolean r0 = r1.isInSearchMode
            if (r0 != 0) goto L612
            o7.A r0 = r1.callbacks
            com.apple.android.music.collection.mediaapi.viewmodel.g r0 = r0.j()
            com.apple.android.music.collection.mediaapi.viewmodel.b r0 = r0.getActionButtonState(r3)
            r6.t()
            r6.f38042c0 = r0
            goto L618
        L612:
            r6.t()
            r5 = 0
            r6.f38042c0 = r5
        L618:
            q8.W2 r0 = new q8.W2
            r0.<init>()
            int r0 = r0.b(r8)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6.t()
            r6.f38031M = r0
            o7.Y r0 = new o7.Y
            r5 = r13
            r0.<init>(r1, r2, r3, r4, r5)
            r6.t()
            r6.f38044k = r0
            I.B0 r0 = new I.B0
            r0.<init>()
            r6.t()
            r6.l = r0
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$h r0 = new com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$h
            r0.<init>()
            r6.t()
            r6.f38045x = r0
            r1.add(r6)
            return r6
    }

    private static final void addHeaderModel$lambda$10$lambda$9(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.apple.android.music.mediaapi.models.Playlist r1, com.apple.android.music.C3843p r2, com.airbnb.epoxy.AbstractC3235l.a r3, int r4) {
            r2 = 0
            if (r3 == 0) goto L6
            androidx.databinding.ViewDataBinding r3 = r3.f37500a
            goto L7
        L6:
            r3 = r2
        L7:
            boolean r4 = r3 instanceof p338q8.AbstractC6019n0
            if (r4 == 0) goto Le
            r2 = r3
            q8.n0 r2 = (p338q8.AbstractC6019n0) r2
        Le:
            if (r2 == 0) goto L2a
            o7.A r3 = r0.callbacks
            androidx.lifecycle.C r3 = r3.getViewLifecycleOwner()
            r2.g0(r3)
            com.apple.android.music.profiles.m r3 = new com.apple.android.music.profiles.m
            r4 = 1
            r3.<init>(r0, r1, r4)
            com.apple.android.music.common.views.CustomCheckBox r0 = r2.f73010c0
            r0.setOnCheckedChangeListener(r3)
            com.apple.android.music.common.CustomImageView r0 = r2.f73006Y
            r1 = 1
            r0.setClipToOutline(r1)
        L2a:
            return
    }

    private static final void addHeaderModel$lambda$10$lambda$9$lambda$8$lambda$7(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1, com.apple.android.music.mediaapi.models.Playlist r2, android.widget.CompoundButton r3, boolean r4) {
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.l.g(r3, r0)
            if (r4 == 0) goto L12
            o7.A r3 = r1.callbacks
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = r1.pageData
            kotlin.jvm.internal.l.d(r0)
            r3.g(r0, r2)
            goto L1c
        L12:
            o7.A r3 = r1.callbacks
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = r1.pageData
            kotlin.jvm.internal.l.d(r0)
            r3.n(r0, r2)
        L1c:
            o7.A r1 = r1.callbacks
            com.apple.android.music.collection.mediaapi.viewmodel.g r1 = r1.j()
            r1.setContainerSelected(r4)
            return
    }

    private static final com.apple.android.music.common.MainActivityViewModel addHeaderModel$lambda$28$lambda$11(p020ai.k<com.apple.android.music.common.MainActivityViewModel> r0) {
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.MainActivityViewModel r0 = (com.apple.android.music.common.MainActivityViewModel) r0
            return r0
    }

    private static final void addHeaderModel$lambda$28$lambda$22(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r4, com.apple.android.music.mediaapi.models.Playlist r5, java.lang.Integer r6, com.apple.android.music.L r7, com.airbnb.epoxy.AbstractC3235l.a r8, int r9) {
            r9 = 0
            if (r8 == 0) goto L6
            androidx.databinding.ViewDataBinding r8 = r8.f37500a
            goto L7
        L6:
            r8 = r9
        L7:
            boolean r0 = r8 instanceof p338q8.M3
            if (r0 == 0) goto Le
            r9 = r8
            q8.M3 r9 = (p338q8.M3) r9
        Le:
            if (r9 == 0) goto Lfa
            com.apple.android.music.collection.mediaapi.controller.b r8 = r4.playlistPresenter
            com.apple.android.music.model.ArtworkVariantType r0 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT
            androidx.lifecycle.MutableLiveData<java.lang.String[]> r1 = r4.headerLiveImageUrls
            r8.getClass()
            com.apple.android.music.collection.mediaapi.controller.b.r(r5, r0, r1)
            androidx.constraintlayout.widget.ConstraintLayout r8 = r9.f70491g0
            r0 = 2131363972(0x7f0a0884, float:1.8347768E38)
            java.lang.Object r0 = r8.getTag(r0)
            if (r0 != 0) goto L30
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$l r0 = new com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$l
            r0.<init>(r4, r7, r9)
            r8.addOnLayoutChangeListener(r0)
            goto L36
        L30:
            kotlin.jvm.internal.l.d(r7)
            r4.checkPendingRestoreHeader(r7, r9)
        L36:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r7 = r4.pageData
            if (r7 == 0) goto L44
            o7.r0 r7 = new o7.r0
            r7.<init>(r4, r5)
            com.apple.android.music.common.views.CustomCheckBox r8 = r9.f70500p0
            r8.setOnCheckedChangeListener(r7)
        L44:
            com.apple.android.music.commerce.fragments.s r7 = new com.apple.android.music.commerce.fragments.s
            r8 = 2
            r7.<init>(r4, r8, r5)
            com.apple.android.music.common.views.CustomTextView r8 = r9.f70486b0
            r8.setOnClickListener(r7)
            com.apple.android.music.common.activity.e r7 = new com.apple.android.music.common.activity.e
            r8 = 2
            r7.<init>(r4, r8, r5)
            com.apple.android.music.common.views.EditorsTextParagraph r8 = r9.f70488d0
            r8.setOnClickListener(r7)
            r7 = 0
            android.view.View$OnClickListener r7 = r4.createPlaybackButtonClickListener(r7)
            r8 = 1
            android.view.View$OnClickListener r8 = r4.createPlaybackButtonClickListener(r8)
            q8.n1 r0 = r9.f70498n0
            q8.h1 r1 = r0.f73022Z
            android.view.View r1 = r1.f30564d
            q8.t1 r2 = r9.f70499o0
            q8.h1 r3 = r2.f73503Z
            android.view.View r3 = r3.f30564d
            android.view.View[] r1 = new android.view.View[]{r1, r3}
            java.util.List r1 = p042bi.o.t(r1)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L7e:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L8e
            java.lang.Object r3 = r1.next()
            android.view.View r3 = (android.view.View) r3
            r3.setOnClickListener(r8)
            goto L7e
        L8e:
            q8.j1 r8 = r0.f73023a0
            android.view.View r8 = r8.f30564d
            q8.h1 r1 = r2.f73505b0
            android.view.View r1 = r1.f30564d
            android.view.View[] r8 = new android.view.View[]{r8, r1}
            java.util.List r8 = p042bi.o.t(r8)
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.Iterator r8 = r8.iterator()
        La4:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto Lb4
            java.lang.Object r1 = r8.next()
            android.view.View r1 = (android.view.View) r1
            r1.setOnClickListener(r7)
            goto La4
        Lb4:
            q8.j1 r7 = r0.f73020X
            android.view.View r7 = r7.f30564d
            com.apple.android.music.collection.fragment.c r8 = new com.apple.android.music.collection.fragment.c
            r1 = 2
            r8.<init>(r4, r1)
            r7.setOnClickListener(r8)
            android.view.View r7 = r0.f30564d
            java.lang.String r8 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            android.view.View r0 = r2.f30564d
            kotlin.jvm.internal.l.f(r0, r8)
            boolean r8 = r4.isInSearchMode
            r4.setPlaybackButtonsState(r7, r0, r8)
            o7.A r7 = r4.callbacks
            androidx.lifecycle.C r7 = r7.getViewLifecycleOwner()
            r9.g0(r7)
            android.view.TextureView r7 = r9.f70497m0
            java.lang.String r8 = "motionView"
            kotlin.jvm.internal.l.f(r7, r8)
            java.lang.String r8 = r9.f70503s0
            java.lang.String r5 = r5.getTitle()
            r4.startCatalogHeaderMotionIfNeeded(r7, r8, r5)
            com.google.android.flexbox.FlexboxLayout r5 = r9.f70484Z
            java.lang.String r7 = "captionAndAudioBadgesFlexbox"
            kotlin.jvm.internal.l.f(r5, r7)
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$m r7 = new com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$m
            r7.<init>(r5, r9, r4, r6)
            p468x2.ViewTreeObserverOnPreDrawListenerC6775t.a(r5, r7)
        Lfa:
            return
    }

    private static final void addHeaderModel$lambda$28$lambda$22$lambda$21$lambda$14(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1, com.apple.android.music.mediaapi.models.Playlist r2, android.widget.CompoundButton r3, boolean r4) {
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.l.g(r3, r0)
            if (r4 == 0) goto L12
            o7.A r3 = r1.callbacks
            com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = r1.pageData
            kotlin.jvm.internal.l.d(r1)
            r3.g(r1, r2)
            return
        L12:
            o7.A r3 = r1.callbacks
            com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = r1.pageData
            kotlin.jvm.internal.l.d(r1)
            r3.n(r1, r2)
            return
    }

    private static final void addHeaderModel$lambda$28$lambda$22$lambda$21$lambda$15(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.apple.android.music.mediaapi.models.Playlist r1, android.view.View r2) {
            o7.E r0 = r0.playlistPageViewController
            kotlin.jvm.internal.l.d(r2)
            r0.A(r1, r2)
            return
    }

    private static final void addHeaderModel$lambda$28$lambda$22$lambda$21$lambda$16(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1, com.apple.android.music.mediaapi.models.Playlist r2, android.view.View r3) {
            float r3 = r3.getAlpha()
            r0 = 1065353216(0x3f800000, float:1.0)
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 != 0) goto L1f
            o7.E r3 = r1.playlistPageViewController
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r2.getAttributes()
            if (r2 == 0) goto L17
            java.lang.String r2 = r2.getName()
            goto L18
        L17:
            r2 = 0
        L18:
            java.lang.String r1 = r1.getNotes()
            r3.N0(r2, r1)
        L1f:
            return
    }

    private static final void addHeaderModel$lambda$28$lambda$22$lambda$21$lambda$19(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, android.view.View r1) {
            r0.handlePlaylistActionButtonClick()
            return
    }

    private static final void addHeaderModel$lambda$28$lambda$24(com.apple.android.music.L r1, com.airbnb.epoxy.AbstractC3235l.a r2) {
            r1 = 0
            if (r2 == 0) goto L6
            androidx.databinding.ViewDataBinding r2 = r2.f37500a
            goto L7
        L6:
            r2 = r1
        L7:
            boolean r0 = r2 instanceof p338q8.M3
            if (r0 == 0) goto Le
            r1 = r2
            q8.M3 r1 = (p338q8.M3) r1
        Le:
            if (r1 == 0) goto L1d
            com.apple.android.music.common.views.CustomTextView r2 = r1.f70485a0
            r0 = 0
            r2.setVisibility(r0)
            com.apple.android.music.common.views.CustomTextView r1 = r1.f70483Y
            r2 = 8
            r1.setVisibility(r2)
        L1d:
            return
    }

    private static final void addHeaderModel$lambda$28$lambda$26(com.apple.android.music.L r0, com.airbnb.epoxy.AbstractC3235l.a r1, float r2, float r3, int r4, int r5) {
            r0 = 0
            if (r1 == 0) goto L6
            androidx.databinding.ViewDataBinding r1 = r1.f37500a
            goto L7
        L6:
            r1 = r0
        L7:
            boolean r4 = r1 instanceof p338q8.M3
            if (r4 == 0) goto Le
            r0 = r1
            q8.M3 r0 = (p338q8.M3) r0
        Le:
            if (r0 == 0) goto L53
            android.view.TextureView r1 = r0.f70497m0
            android.view.TextureView$SurfaceTextureListener r1 = r1.getSurfaceTextureListener()
            java.util.Objects.toString(r1)
            java.lang.String r0 = r0.f70503s0
            if (r0 == 0) goto L53
            boolean r0 = r1 instanceof Y7.d
            if (r0 == 0) goto L53
            r0 = 1120403456(0x42c80000, float:100.0)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            r4 = 0
            if (r0 != 0) goto L29
            goto L2d
        L29:
            int r0 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r0 != 0) goto L33
        L2d:
            r0 = r1
            Y7.d r0 = (Y7.d) r0
            r0.c()
        L33:
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L44
            r0 = r1
            Y7.d r0 = (Y7.d) r0
            boolean r3 = r0.c()
            if (r3 != 0) goto L44
            r0.b()
            return
        L44:
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 > 0) goto L53
            Y7.d r1 = (Y7.d) r1
            boolean r0 = r1.c()
            if (r0 == 0) goto L53
            r1.a()
        L53:
            return
    }

    private static final void addHeaderModel$lambda$28$lambda$27(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.apple.android.music.L r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            if (r3 == 0) goto Lc
            r1 = 1
            if (r3 == r1) goto L6
            return
        L6:
            com.apple.android.music.viewmodel.FloatingElementsViewModel r0 = r0.floatingElementsViewModel
            r0.setTopGradientVisible(r1)
            return
        Lc:
            com.apple.android.music.viewmodel.FloatingElementsViewModel r0 = r0.floatingElementsViewModel
            r1 = 0
            r0.setTopGradientVisible(r1)
            return
    }

    private static final void addHeaderModel$lambda$53$lambda$50(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r2, java.lang.String r3, com.apple.android.music.mediaapi.models.Playlist r4, boolean r5, java.lang.Integer r6, com.apple.android.music.K r7, com.airbnb.epoxy.AbstractC3235l.a r8, int r9) {
            r9 = 0
            if (r8 == 0) goto L6
            androidx.databinding.ViewDataBinding r8 = r8.f37500a
            goto L7
        L6:
            r8 = r9
        L7:
            boolean r0 = r8 instanceof p338q8.J3
            if (r0 == 0) goto Le
            r9 = r8
            q8.J3 r9 = (p338q8.J3) r9
        Le:
            if (r9 == 0) goto L150
            r8 = 0
            android.view.View r0 = r9.f70221X
            if (r0 == 0) goto L1f
            boolean r1 = r2.isInSearchMode
            if (r1 == 0) goto L1b
            r1 = 4
            goto L1c
        L1b:
            r1 = r8
        L1c:
            r0.setVisibility(r1)
        L1f:
            androidx.constraintlayout.widget.ConstraintLayout r0 = r9.f70232i0
            r1 = 2131363972(0x7f0a0884, float:1.8347768E38)
            java.lang.Object r1 = r0.getTag(r1)
            if (r1 != 0) goto L33
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$n r1 = new com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$n
            r1.<init>(r2, r7, r9)
            r0.addOnLayoutChangeListener(r1)
            goto L39
        L33:
            kotlin.jvm.internal.l.d(r7)
            r2.checkPendingRestoreHeader(r7, r9)
        L39:
            java.util.Map r7 = r4.getAllArtworkTokens()
            r4.getImageUrl()
            java.util.Objects.toString(r7)
            if (r5 != 0) goto L63
            e.i r5 = r2.context
            android.content.res.Resources r5 = r5.getResources()
            r7 = 2131034133(0x7f050015, float:1.7678775E38)
            boolean r5 = r5.getBoolean(r7)
            if (r5 == 0) goto L5e
            boolean r5 = r4.isUserCreatedPlaylist()
            if (r5 == 0) goto L5e
            r2.loadUserPlaylistArtworkForTablet(r4, r3)
            goto L63
        L5e:
            com.apple.android.music.model.ArtworkVariantType r5 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            r2.populateNonUberArtwork(r4, r3, r5)
        L63:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r3 = r2.pageData
            if (r3 == 0) goto L71
            o7.P r3 = new o7.P
            r3.<init>(r2, r4)
            com.apple.android.music.common.views.CustomCheckBox r5 = r9.f70237n0
            r5.setOnCheckedChangeListener(r3)
        L71:
            e.i r3 = r2.context
            android.content.res.Resources r3 = r3.getResources()
            r5 = 2131034127(0x7f05000f, float:1.7678763E38)
            boolean r3 = r3.getBoolean(r5)
            if (r3 != 0) goto L8a
            o7.Q r3 = new o7.Q
            r3.<init>(r2, r4)
            com.apple.android.music.common.CustomImageView r5 = r9.f70230g0
            r5.setOnClickListener(r3)
        L8a:
            com.apple.android.music.common.actionsheet.b r3 = new com.apple.android.music.common.actionsheet.b
            r5 = 1
            r3.<init>(r2, r5, r4)
            com.apple.android.music.common.views.CustomTextView r5 = r9.f70227d0
            r5.setOnClickListener(r3)
            com.apple.android.music.common.actionsheet.c r3 = new com.apple.android.music.common.actionsheet.c
            r5 = 1
            r3.<init>(r2, r5, r4)
            com.apple.android.music.common.views.EditorsTextParagraph r5 = r9.f70229f0
            r5.setOnClickListener(r3)
            android.view.View$OnClickListener r3 = r2.createPlaybackButtonClickListener(r8)
            r5 = 1
            android.view.View$OnClickListener r5 = r2.createPlaybackButtonClickListener(r5)
            q8.n1 r7 = r9.f70235l0
            q8.h1 r8 = r7.f73022Z
            android.view.View r8 = r8.f30564d
            q8.t1 r0 = r9.f70236m0
            q8.h1 r1 = r0.f73503Z
            android.view.View r1 = r1.f30564d
            android.view.View[] r8 = new android.view.View[]{r8, r1}
            java.util.List r8 = p042bi.o.t(r8)
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.Iterator r8 = r8.iterator()
        Lc3:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto Ld3
            java.lang.Object r1 = r8.next()
            android.view.View r1 = (android.view.View) r1
            r1.setOnClickListener(r5)
            goto Lc3
        Ld3:
            q8.j1 r5 = r7.f73023a0
            android.view.View r5 = r5.f30564d
            q8.h1 r8 = r0.f73505b0
            android.view.View r8 = r8.f30564d
            android.view.View[] r5 = new android.view.View[]{r5, r8}
            java.util.List r5 = p042bi.o.t(r5)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        Le9:
            boolean r8 = r5.hasNext()
            if (r8 == 0) goto Lf9
            java.lang.Object r8 = r5.next()
            android.view.View r8 = (android.view.View) r8
            r8.setOnClickListener(r3)
            goto Le9
        Lf9:
            q8.j1 r3 = r7.f73020X
            android.view.View r3 = r3.f30564d
            o7.S r5 = new o7.S
            r5.<init>(r2)
            r3.setOnClickListener(r5)
            android.view.View r3 = r7.f30564d
            java.lang.String r5 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r3, r5)
            android.view.View r7 = r0.f30564d
            kotlin.jvm.internal.l.f(r7, r5)
            boolean r5 = r2.isInSearchMode
            r2.setPlaybackButtonsState(r3, r7, r5)
            o7.A r3 = r2.callbacks
            androidx.lifecycle.C r3 = r3.getViewLifecycleOwner()
            r9.g0(r3)
            android.view.TextureView r3 = r9.f70239p0
            java.lang.String r5 = "videoTexture"
            kotlin.jvm.internal.l.f(r3, r5)
            java.lang.String r5 = r9.f70242s0
            java.lang.String r7 = r4.getTitle()
            r2.startCatalogHeaderMotionIfNeeded(r3, r5, r7)
            r3 = 2131364357(0x7f0a0a05, float:1.8348549E38)
            android.view.View r5 = r9.f30564d
            android.view.View r3 = r5.findViewById(r3)
            com.apple.android.music.collection.mediaapi.viewmodel.k r5 = new com.apple.android.music.collection.mediaapi.viewmodel.k
            r7 = 2
            r5.<init>(r2, r7, r4)
            r3.setOnClickListener(r5)
            com.google.android.flexbox.FlexboxLayout r3 = r9.f70225b0
            java.lang.String r4 = "captionAndAudioBadgesFlexbox"
            kotlin.jvm.internal.l.f(r3, r4)
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$o r4 = new com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$o
            r4.<init>(r3, r9, r2, r6)
            p468x2.ViewTreeObserverOnPreDrawListenerC6775t.a(r3, r4)
        L150:
            return
    }

    private static final void addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$40(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1, com.apple.android.music.mediaapi.models.Playlist r2, android.widget.CompoundButton r3, boolean r4) {
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.l.g(r3, r0)
            if (r4 == 0) goto L12
            o7.A r3 = r1.callbacks
            com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = r1.pageData
            kotlin.jvm.internal.l.d(r1)
            r3.g(r1, r2)
            return
        L12:
            o7.A r3 = r1.callbacks
            com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = r1.pageData
            kotlin.jvm.internal.l.d(r1)
            r3.n(r1, r2)
            return
    }

    private static final void addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$41(com.apple.android.music.mediaapi.models.Playlist r13, com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r14, android.view.View r15) {
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r13.getLibraryAttributes()
            java.lang.String r1 = "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes"
            kotlin.jvm.internal.l.e(r0, r1)
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r0 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r0
            boolean r0 = r0.isCollaborative()
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L2b
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r13.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r0, r1)
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r0 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r0
            int r0 = r0.getContainerCollaboratorStatus()
            B6.a r4 = B6.a.Host
            int r4 = r4.a()
            if (r0 != r4) goto L29
            goto L2b
        L29:
            r0 = r2
            goto L2c
        L2b:
            r0 = r3
        L2c:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r13.getLibraryAttributes()
            boolean r5 = r4 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            r6 = 0
            if (r5 == 0) goto L38
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r4 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r4
            goto L39
        L38:
            r4 = r6
        L39:
            if (r4 == 0) goto Lef
            boolean r4 = r4.isEditable()
            if (r4 != r3) goto Lef
            if (r0 == 0) goto Lef
            java.util.Map r0 = r13.getRelationships()
            if (r0 == 0) goto L60
            java.lang.String r4 = "tracks"
            java.lang.Object r0 = r0.get(r4)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            if (r0 == 0) goto L60
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getEntities()
            if (r0 == 0) goto L60
            java.lang.Object r0 = p042bi.n.W(r2, r0)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            goto L61
        L60:
            r0 = r6
        L61:
            o7.E r2 = r14.playlistPageViewController
            kotlin.jvm.internal.l.d(r15)
            androidx.lifecycle.MutableLiveData<java.lang.String[]> r14 = r14.headerLiveImageUrls
            java.lang.Object r14 = r14.getValue()
            java.lang.String[] r14 = (java.lang.String[]) r14
            r2.getClass()
            android.os.Bundle r9 = new android.os.Bundle
            r9.<init>()
            java.lang.String r2 = "launchMode"
            r9.putInt(r2, r3)
            java.lang.Long r2 = r13.getPersistentId()
            if (r2 == 0) goto L86
            long r4 = r2.longValue()
            goto L88
        L86:
            r4 = 0
        L88:
            java.lang.String r2 = "intent_key_edit_playlist_item_id"
            r9.putLong(r2, r4)
            java.lang.String r2 = "artworks_url"
            r9.putStringArray(r2, r14)
            java.lang.String r14 = "artwork_url"
            java.lang.String r2 = r13.getImageUrl()
            r9.putString(r14, r2)
            com.apple.android.music.utils.w0 r14 = com.apple.android.music.utils.EnumC4181w0.COVER_ONLY
            com.apple.android.music.utils.ExtensionsKt.k(r9, r14)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r14 = r13.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r14, r1)
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r14 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r14
            boolean r14 = r14.getCanRemoveItems()
            r14 = r14 ^ r3
            java.lang.String r1 = "intent_key_edit_title"
            r9.putBoolean(r1, r14)
            java.lang.String r14 = "playlists_edit_title"
            java.lang.String r13 = r13.getTitle()
            r9.putString(r14, r13)
            java.lang.String r13 = "mediaentity_item"
            r9.putSerializable(r13, r0)
            if (r0 == 0) goto Lc8
            java.lang.String r13 = r0.getArtworkBGColor()
            goto Lc9
        Lc8:
            r13 = r6
        Lc9:
            java.lang.String r14 = "artwork_background_color"
            r9.putString(r14, r13)
            O4.w r7 = O4.Q.a(r15)
            java.lang.String r13 = "intent_destination_id"
            r14 = 2131362547(0x7f0a02f3, float:1.8344878E38)
            int r8 = r9.getInt(r13, r14)
            r11 = 0
            r12 = 12
            r10 = 0
            M9.p.p(r7, r8, r9, r10, r11, r12)
            android.content.Context r13 = r15.getContext()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r14 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r15 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.String r0 = "editCover"
            com.apple.android.music.metrics.b.v(r13, r14, r15, r0, r6)
        Lef:
            return
    }

    private static final void addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$42(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.apple.android.music.mediaapi.models.Playlist r1, android.view.View r2) {
            o7.E r0 = r0.playlistPageViewController
            kotlin.jvm.internal.l.d(r2)
            r0.A(r1, r2)
            return
    }

    private static final void addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$43(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1, com.apple.android.music.mediaapi.models.Playlist r2, android.view.View r3) {
            float r3 = r3.getAlpha()
            r0 = 1065353216(0x3f800000, float:1.0)
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 != 0) goto L1f
            o7.E r3 = r1.playlistPageViewController
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r2.getAttributes()
            if (r2 == 0) goto L17
            java.lang.String r2 = r2.getName()
            goto L18
        L17:
            r2 = 0
        L18:
            java.lang.String r1 = r1.getNotes()
            r3.N0(r2, r1)
        L1f:
            return
    }

    private static final void addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$46(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, android.view.View r1) {
            r0.handlePlaylistActionButtonClick()
            return
    }

    private static final void addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$47(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.apple.android.music.mediaapi.models.Playlist r1, android.view.View r2) {
            o7.E r0 = r0.playlistPageViewController
            kotlin.jvm.internal.l.d(r2)
            r0.A(r1, r2)
            return
    }

    private static final void addHeaderModel$lambda$53$lambda$52(com.apple.android.music.K r1, com.airbnb.epoxy.AbstractC3235l.a r2) {
            r1 = 0
            if (r2 == 0) goto L6
            androidx.databinding.ViewDataBinding r2 = r2.f37500a
            goto L7
        L6:
            r2 = r1
        L7:
            boolean r0 = r2 instanceof p338q8.J3
            if (r0 == 0) goto Le
            r1 = r2
            q8.J3 r1 = (p338q8.J3) r1
        Le:
            if (r1 == 0) goto L26
            r2 = 0
            android.view.View r0 = r1.f70221X
            if (r0 == 0) goto L18
            r0.setVisibility(r2)
        L18:
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70226c0
            r0.setVisibility(r2)
            com.apple.android.music.common.views.CustomTextView r1 = r1.f70224a0
            if (r1 == 0) goto L26
            r2 = 8
            r1.setVisibility(r2)
        L26:
            return
    }

    private static final void addModels$lambda$1$lambda$0(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r7, com.apple.android.music.D0 r8, com.airbnb.epoxy.AbstractC3235l.a r9, android.view.View r10, int r11) {
            com.apple.android.medialibrary.library.MediaLibrary r8 = com.apple.android.medialibrary.library.a.d0()
            if (r8 == 0) goto L25
            com.apple.android.medialibrary.library.a r8 = (com.apple.android.medialibrary.library.a) r8
            boolean r8 = r8.isReady()
            r9 = 1
            if (r8 != r9) goto L25
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$b r8 = r7.addMusicCallback
            r8.startAddMusicMode()
            e.i r0 = r7.context
            com.apple.android.music.metrics.b r7 = com.apple.android.music.metrics.b.INSTANCE
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SELECT
            r4 = 0
            r5 = 0
            java.lang.String r3 = "addMusic"
            r6 = 0
            com.apple.android.music.metrics.b.t(r0, r1, r2, r3, r4, r5, r6)
            return
        L25:
            r7.postError()
            return
    }

    private final void addNoSearchResultsModel() {
            r3 = this;
            com.apple.android.music.Q r0 = new com.apple.android.music.Q
            r0.<init>()
            java.lang.String r1 = "playlist_no_search_results"
            r0.p(r1)
            e.i r1 = r3.context
            r2 = 2132019441(0x7f1408f1, float:1.9677217E38)
            java.lang.String r1 = r1.getString(r2)
            r0.t()
            r0.f38158x = r1
            int r1 = r3.softKeyboardVisibleHeight
            r0.t()
            r0.f38159y = r1
            boolean r1 = r3.isDarkArtwork()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.t()
            r0.f38156H = r1
            G8.w r1 = new G8.w
            r2 = 9
            r1.<init>(r3, r2)
            r0.t()
            r0.f38157k = r1
            J3.B r1 = new J3.B
            r1.<init>()
            r0.t()
            r0.l = r1
            r3.add(r0)
            return
    }

    private static final void addNoSearchResultsModel$lambda$102$lambda$101(com.apple.android.music.Q r1, com.airbnb.epoxy.AbstractC3235l.a r2) {
            androidx.databinding.ViewDataBinding r1 = r2.f37500a
            boolean r2 = r1 instanceof p338q8.AbstractC6173w2
            if (r2 == 0) goto L9
            q8.w2 r1 = (p338q8.AbstractC6173w2) r1
            goto La
        L9:
            r1 = 0
        La:
            if (r1 == 0) goto L25
            android.view.View r1 = r1.f30564d
            if (r1 == 0) goto L25
            android.view.ViewGroup$LayoutParams r2 = r1.getLayoutParams()
            if (r2 == 0) goto L1d
            r0 = -1
            r2.height = r0
            r1.setLayoutParams(r2)
            return
        L1d:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"
            r1.<init>(r2)
            throw r1
        L25:
            return
    }

    private static final void addNoSearchResultsModel$lambda$102$lambda$99(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.apple.android.music.Q r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            androidx.databinding.ViewDataBinding r1 = r2.f37500a
            boolean r2 = r1 instanceof p338q8.AbstractC6173w2
            if (r2 == 0) goto L9
            q8.w2 r1 = (p338q8.AbstractC6173w2) r1
            goto La
        L9:
            r1 = 0
        La:
            if (r1 == 0) goto L18
            android.view.View r1 = r1.f30564d
            if (r1 == 0) goto L18
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$p r2 = new com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$p
            r2.<init>(r0, r1)
            p468x2.ViewTreeObserverOnPreDrawListenerC6775t.a(r1, r2)
        L18:
            return
    }

    private final com.airbnb.epoxy.AbstractC3245w<?> addTrackModel(com.apple.android.music.mediaapi.models.MediaEntity r8, int r9) {
            r7 = this;
            r0 = 1
            o7.A r1 = r7.callbacks
            androidx.lifecycle.C r1 = r1.getViewLifecycleOwner()
            q7.e r2 = new q7.e
            r2.<init>(r8)
            r2.l = r1
            java.lang.String r1 = r8.getId()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r1)
            r3.append(r9)
            java.lang.String r1 = r3.toString()
            r2.p(r1)
            boolean r1 = r7.shouldShowTrackPosition()
            r3 = 0
            if (r1 == 0) goto L7f
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r8.getLibraryAttributes()
            boolean r4 = r1 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            if (r4 == 0) goto L36
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r1
            goto L37
        L36:
            r1 = r3
        L37:
            if (r1 == 0) goto L42
            int r1 = r1.getPositionInPlaylist()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L43
        L42:
            r1 = r3
        L43:
            boolean r4 = r7.isInSearchMode
            if (r4 == 0) goto L66
            if (r1 == 0) goto L59
            int r4 = r1.intValue()
            if (r4 <= 0) goto L59
            int r1 = r1.intValue()
            r2.t()
            r2.f69441H = r1
            goto L7f
        L59:
            o7.A r1 = r7.callbacks
            int r1 = r1.getSearchItemPos(r8)
            int r1 = r1 + r0
            r2.t()
            r2.f69441H = r1
            goto L7f
        L66:
            if (r1 == 0) goto L78
            int r4 = r1.intValue()
            if (r4 <= 0) goto L78
            int r1 = r1.intValue()
            r2.t()
            r2.f69441H = r1
            goto L7f
        L78:
            int r1 = r9 + 1
            r2.t()
            r2.f69441H = r1
        L7f:
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r8.getAttributes()
            if (r1 == 0) goto L90
            java.lang.String r1 = r1.getName()
            if (r1 == 0) goto L90
            r2.t()
            r2.f69443M = r1
        L90:
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r8.getAttributes()
            if (r1 == 0) goto La1
            java.lang.String r1 = r1.getArtistName()
            if (r1 == 0) goto La1
            r2.t()
            r2.f69444Q = r1
        La1:
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r8.getAttributes()
            if (r1 == 0) goto Lac
            java.lang.String r1 = r1.getContentRating()
            goto Lad
        Lac:
            r1 = r3
        Lad:
            r4 = 0
            if (r1 == 0) goto Lb9
            int r1 = r1.length()
            if (r1 != 0) goto Lb7
            goto Lb9
        Lb7:
            r1 = r4
            goto Lba
        Lb9:
            r1 = r0
        Lba:
            r1 = r1 ^ r0
            r2.t()
            r2.f69447V = r1
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r8.getAttributes()
            if (r1 == 0) goto Ld5
            java.lang.Boolean r1 = r1.isPlaying()
            if (r1 == 0) goto Ld5
            boolean r1 = r1.booleanValue()
            r2.t()
            r2.f69446U = r1
        Ld5:
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r8.getAttributes()
            if (r1 == 0) goto Lea
            java.lang.Boolean r1 = r1.isPreviewPlaying()
            if (r1 == 0) goto Lea
            boolean r1 = r1.booleanValue()
            r2.t()
            r2.f69455d0 = r1
        Lea:
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r8.getAttributes()
            if (r1 == 0) goto Lff
            java.lang.Float r1 = r1.getPreviewProgress()
            if (r1 == 0) goto Lff
            float r1 = r1.floatValue()
            r2.t()
            r2.f69456e0 = r1
        Lff:
            com.apple.android.music.collection.mediaapi.controller.b r1 = r7.playlistPresenter
            boolean r1 = r1.f38571b
            r2.t()
            r2.f69448W = r1
            boolean r1 = r7.isItemAvailable(r8)
            r2.t()
            r2.f69450Y = r1
            boolean r1 = com.apple.android.music.collection.mediaapi.controller.b.c.g(r8)
            r2.t()
            r2.f69457f0 = r1
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r8.getAttributes()
            if (r1 == 0) goto L133
            java.lang.Long r1 = r1.getDurationInMillis()
            if (r1 == 0) goto L133
            long r5 = r1.longValue()
            java.lang.String r1 = com.apple.android.music.collection.mediaapi.controller.b.c.d(r5)
            r2.t()
            r2.f69445T = r1
        L133:
            o7.A r1 = r7.callbacks
            java.lang.Boolean r1 = r1.isItemInSession(r8)
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.l.c(r1, r5)
            r2.t()
            r2.f69449X = r1
            boolean r1 = r8.isAvailable()
            if (r1 == 0) goto L1a1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r8.getLibraryAttributes()
            if (r1 == 0) goto L19d
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r8.getLibraryAttributes()
            if (r1 == 0) goto L15f
            int r1 = r1.getActionButtonState()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L160
        L15f:
            r1 = r3
        L160:
            if (r1 != 0) goto L163
            goto L16a
        L163:
            int r5 = r1.intValue()
            r6 = 4
            if (r5 == r6) goto L183
        L16a:
            if (r1 != 0) goto L16d
            goto L175
        L16d:
            int r1 = r1.intValue()
            r5 = 2
            if (r1 != r5) goto L175
            goto L183
        L175:
            com.apple.android.music.download.controller.a r1 = com.apple.android.music.download.controller.a.f43025a
            r1.getClass()
            int r1 = com.apple.android.music.download.controller.a.i(r8)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            goto L191
        L183:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r8.getLibraryAttributes()
            if (r1 == 0) goto L191
            int r1 = r1.getActionButtonState()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
        L191:
            if (r3 == 0) goto L198
            int r1 = r3.intValue()
            goto L199
        L198:
            r1 = r4
        L199:
            r2.R(r1)
            goto L1a6
        L19d:
            r2.R(r4)
            goto L1a6
        L1a1:
            r1 = 100
            r2.R(r1)
        L1a6:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r8.getLibraryAttributes()
            if (r1 == 0) goto L1c1
            boolean r1 = r1.isDownloaded()
            if (r1 != r0) goto L1c1
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r8.getAttributes()
            if (r1 == 0) goto L1d6
            r3 = 0
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            r1.setDownloadProgress(r3)
            goto L1d6
        L1c1:
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r8.getAttributes()
            if (r1 == 0) goto L1d6
            java.lang.Float r1 = r1.getDownloadProgress()
            if (r1 == 0) goto L1d6
            float r1 = r1.floatValue()
            r2.t()
            r2.f69454c0 = r1
        L1d6:
            o7.A r1 = r7.callbacks
            com.apple.android.music.collection.mediaapi.viewmodel.g r1 = r1.j()
            java.lang.String r3 = "null cannot be cast to non-null type com.apple.android.music.common.BaseViewModel"
            kotlin.jvm.internal.l.e(r1, r3)
            com.apple.android.music.common.BaseViewModel r1 = (com.apple.android.music.common.BaseViewModel) r1
            boolean r1 = r1.getHasNetworkConnection()
            r1 = r1 ^ r0
            r2.t()
            r2.f69452a0 = r1
            java.lang.Boolean r1 = r7.buildPassCollabEnabled
            if (r1 == 0) goto L1f6
            boolean r1 = r1.booleanValue()
            goto L200
        L1f6:
            boolean r1 = com.apple.android.music.utils.C4153i.t()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r1)
            r7.buildPassCollabEnabled = r3
        L200:
            if (r1 == 0) goto L20f
            boolean r1 = r7.mediaEntityHasCollabAttributes(r8)
            if (r1 == 0) goto L20f
            com.apple.android.music.collection.mediaapi.controller.b r1 = r7.playlistPresenter
            boolean r1 = r1.f38571b
            if (r1 != 0) goto L20f
            goto L210
        L20f:
            r0 = r4
        L210:
            r2.t()
            r2.f69458g0 = r0
            m7.f r0 = r7.buildPassColorScheme
            if (r0 != 0) goto L21f
            m7.f r0 = r7.getColorScheme()
            r7.buildPassColorScheme = r0
        L21f:
            r2.t()
            r2.f69451Z = r0
            com.apple.android.music.mediaapi.models.Playlist r0 = r7.playlist
            if (r0 == 0) goto L26e
            o7.Z r0 = new o7.Z
            r0.<init>(r9, r7, r8)
            r2.t()
            com.airbnb.epoxy.q0 r1 = new com.airbnb.epoxy.q0
            r1.<init>(r0)
            r2.f69459h0 = r1
            J4.T1 r0 = new J4.T1
            r0.<init>(r7, r8, r9)
            r2.t()
            com.airbnb.epoxy.q0 r1 = new com.airbnb.epoxy.q0
            r1.<init>(r0)
            r2.f69460i0 = r1
            o7.a0 r0 = new o7.a0
            r0.<init>(r9, r7, r8)
            r2.t()
            com.airbnb.epoxy.q0 r1 = new com.airbnb.epoxy.q0
            r1.<init>(r0)
            r2.f69461j0 = r1
            o7.b0 r0 = new o7.b0
            r0.<init>(r9, r7, r8)
            r2.t()
            com.airbnb.epoxy.q0 r1 = new com.airbnb.epoxy.q0
            r1.<init>(r0)
            r2.f69462k0 = r1
            o7.c0 r0 = new o7.c0
            r0.<init>(r9, r7, r8)
            r2.t()
            r2.f69487m0 = r0
        L26e:
            return r2
    }

    private static final void addTrackModel$lambda$91$lambda$84(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r7, com.apple.android.music.mediaapi.models.MediaEntity r8, int r9, p337q7.e r10, q7.d.a r11, android.view.View r12, int r13) {
            com.apple.android.music.collection.mediaapi.controller.b r1 = r7.playlistPresenter
            boolean r1 = r1.f38571b
            r3 = 0
            if (r1 == 0) goto L3c
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r7.currentlyPreviewingSuggestedItem
            boolean r1 = kotlin.jvm.internal.l.c(r1, r8)
            if (r1 != 0) goto L34
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r7.currentlyPreviewingSuggestedItem
            if (r1 == 0) goto L23
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r1.getAttributes()
            if (r1 == 0) goto L23
            java.lang.Boolean r1 = r1.isPreviewPlaying()
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r3 = kotlin.jvm.internal.l.c(r1, r3)
        L23:
            if (r3 == 0) goto L34
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r7.currentlyPreviewingSuggestedItem
            if (r1 == 0) goto L34
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r1.getAttributes()
            if (r1 == 0) goto L34
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r1.setPreviewPlaying(r3)
        L34:
            o7.A r1 = r7.callbacks
            r1.k(r8)
            r7.currentlyPreviewingSuggestedItem = r8
            return
        L3c:
            int r4 = r7.getPlaylistItemIndex(r8)
            o7.A r1 = r7.callbacks
            java.util.List r1 = r1.getSearchResultItems()
            if (r1 == 0) goto L4b
            r1.size()
        L4b:
            boolean r5 = r7.isInSearchMode
            if (r5 == 0) goto L91
            r5 = r1
            java.util.Collection r5 = (java.util.Collection) r5
            r6 = 1
            if (r5 == 0) goto L5e
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L5c
            goto L5e
        L5c:
            r5 = r3
            goto L5f
        L5e:
            r5 = r6
        L5f:
            if (r5 != 0) goto L91
            int r5 = r13 + (-1)
            int r6 = r1.size()
            if (r5 >= r6) goto L91
            p7.a r2 = new p7.a
            java.util.Collection r1 = (java.util.Collection) r1
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = new com.apple.android.music.mediaapi.models.MediaEntity[r3]
            java.lang.Object[] r1 = r1.toArray(r4)
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r1
            android.os.Bundle r4 = r7.arguments
            com.apple.android.music.mediaapi.models.Playlist r6 = r7.playlist
            r2.<init>(r1, r4, r6)
            com.apple.android.music.model.CollectionItemView r1 = r2.getItemAtIndex(r5)
            e.i r0 = r7.context
            android.util.Pair[] r3 = new android.util.Pair[r3]
            r4 = 24
            r5 = 0
            r9 = r0
            r8 = r1
            r7 = r2
            r11 = r3
            r12 = r4
            r10 = r5
            com.apple.android.music.player.L0.x(r7, r8, r9, r10, r11, r12)
            return
        L91:
            o7.E r1 = r7.playlistPageViewController
            r3 = r1
            com.apple.android.music.mediaapi.models.Playlist r1 = r7.playlist
            kotlin.jvm.internal.l.d(r1)
            kotlin.jvm.internal.l.d(r12)
            android.os.Bundle r5 = r7.arguments
            r2 = r8
            r0 = r3
            r3 = r12
            r0.L0(r1, r2, r3, r4, r5)
            return
    }

    private static final boolean addTrackModel$lambda$91$lambda$85(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, p337q7.e r4, q7.d.a r5, android.view.View r6, int r7) {
            r1.getPlaylistItemIndex(r2)
            r3 = r1
            o7.E r1 = r3.playlistPageViewController
            r4 = r3
            r3 = r2
            com.apple.android.music.mediaapi.models.Playlist r2 = r4.playlist
            kotlin.jvm.internal.l.d(r2)
            kotlin.jvm.internal.l.d(r6)
            int r5 = r7 + (-1)
            android.os.Bundle r4 = r4.arguments
            r0 = r6
            r6 = r4
            r4 = r0
            boolean r1 = r1.M0(r2, r3, r4, r5, r6)
            return r1
    }

    private static final void addTrackModel$lambda$91$lambda$86(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, p337q7.e r4, q7.d.a r5, android.view.View r6, int r7) {
            r1.getPlaylistItemIndex(r2)
            r3 = r1
            o7.E r1 = r3.playlistPageViewController
            r4 = r3
            r3 = r2
            com.apple.android.music.mediaapi.models.Playlist r2 = r4.playlist
            kotlin.jvm.internal.l.d(r2)
            kotlin.jvm.internal.l.d(r6)
            int r5 = r7 + (-1)
            android.os.Bundle r4 = r4.arguments
            r0 = r6
            r6 = r4
            r4 = r0
            r1.M0(r2, r3, r4, r5, r6)
            return
    }

    private static final void addTrackModel$lambda$91$lambda$87(int r0, com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, p337q7.e r3, q7.d.a r4, android.view.View r5, int r6) {
            o7.E r0 = r1.playlistPageViewController
            com.apple.android.music.mediaapi.models.Playlist r1 = r1.playlist
            kotlin.jvm.internal.l.d(r1)
            r0.getClass()
            java.lang.String r3 = "item"
            kotlin.jvm.internal.l.g(r2, r3)
            com.apple.android.music.common.ReactionsFragment r3 = new com.apple.android.music.common.ReactionsFragment
            r3.<init>()
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            java.lang.String r5 = "mediaentity_item"
            r4.putSerializable(r5, r2)
            java.lang.Long r1 = r1.getPersistentId()
            if (r1 == 0) goto L29
            long r1 = r1.longValue()
            goto L2b
        L29:
            r1 = 0
        L2b:
            java.lang.String r5 = "medialibrary_pid"
            r4.putLong(r5, r1)
            r3.setArguments(r4)
            com.apple.android.music.common.activity.BaseActivity r0 = r0.I()
            androidx.fragment.app.H r0 = r0.M()
            java.lang.String r1 = "reactions"
            r3.show(r0, r1)
            return
    }

    private static final void addTrackModel$lambda$91$lambda$90(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, p337q7.e r4, q7.d.a r5, int r6) {
            android.widget.ImageView r4 = r5.i()
            com.apple.android.music.search.fragments.viewpager.w r6 = new com.apple.android.music.search.fragments.viewpager.w
            r0 = 1
            r6.<init>(r0)
            r4.setOnClickListener(r6)
            com.apple.android.music.common.views.CustomCheckBox r4 = r5.d()
            com.apple.android.music.search.fragments.viewpager.x r5 = new com.apple.android.music.search.fragments.viewpager.x
            r5.<init>(r3, r1, r2)
            r4.setOnCheckedChangeListener(r5)
            return
    }

    private static final void addTrackModel$lambda$91$lambda$90$lambda$88(android.view.View r0) {
            return
    }

    private static final void addTrackModel$lambda$91$lambda$90$lambda$89(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, android.widget.CompoundButton r4, boolean r5) {
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.l.g(r4, r0)
            if (r5 == 0) goto L12
            o7.A r4 = r1.callbacks
            com.apple.android.music.mediaapi.models.Playlist r1 = r1.playlist
            kotlin.jvm.internal.l.d(r1)
            r4.o(r2, r1, r3)
            return
        L12:
            o7.A r4 = r1.callbacks
            com.apple.android.music.mediaapi.models.Playlist r1 = r1.playlist
            kotlin.jvm.internal.l.d(r1)
            r4.a(r2, r1, r3)
            return
    }

    public static /* synthetic */ android.animation.Animator animateHeader$default(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, boolean r1, long r2, androidx.databinding.ViewDataBinding r4, int r5, java.lang.Object r6) {
            r6 = r5 & 2
            if (r6 == 0) goto L6
            r2 = 250(0xfa, double:1.235E-321)
        L6:
            r5 = r5 & 4
            if (r5 == 0) goto Lb
            r4 = 0
        Lb:
            android.animation.Animator r0 = r0.animateHeader(r1, r2, r4)
            return r0
    }

    private static final java.lang.Object animateHeader$lambda$159(kotlin.jvm.internal.F r3, boolean r4, com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r5, boolean r6) {
            T r3 = r3.f62969a
            android.view.View r3 = (android.view.View) r3
            r0 = 0
            if (r3 == 0) goto L39
            r1 = 2131363446(0x7f0a0676, float:1.8346701E38)
            android.view.View r3 = r3.findViewById(r1)
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            if (r3 == 0) goto L39
            if (r4 == 0) goto L1a
            r5.setSearchWidgetIcon(r3, r6)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L1a:
            o7.A r4 = r5.callbacks
            androidx.lifecycle.C r4 = r4.getViewLifecycleOwner()
            androidx.lifecycle.x r4 = E.a.g(r4)
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$r r1 = new com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$r
            r2 = 2
            r1.<init>(r2, r0)
            r2 = 3
            Nj.J0 r4 = Nj.C1699g.c(r4, r0, r0, r1, r2)
            o7.d0 r0 = new o7.d0
            r0.<init>(r5, r3, r6)
            Nj.a0 r3 = r4.G(r0)
            return r3
        L39:
            return r0
    }

    private static final kotlin.Unit animateHeader$lambda$159$lambda$158$lambda$157(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, android.widget.ImageView r1, boolean r2, java.lang.Throwable r3) {
            r0.animateSearchWidgetIcon(r1, r2)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private final android.animation.Animator animateNonUberHeader(boolean r20, p338q8.J3 r21, long r22) {
            r19 = this;
            r0 = r19
            r1 = r21
            e.i r4 = r0.context
            android.content.res.Resources r4 = r4.getResources()
            r5 = 2131166584(0x7f070578, float:1.7947417E38)
            float r4 = r4.getDimension(r5)
            e.i r5 = r0.context
            android.content.res.Resources r5 = r5.getResources()
            r6 = 2131165414(0x7f0700e6, float:1.7945044E38)
            int r5 = r5.getDimensionPixelSize(r6)
            r6 = 2
            int r7 = r5 * 2
            q8.n1 r8 = r1.f70235l0
            android.view.View r8 = r8.f30564d
            kotlin.jvm.internal.l.d(r8)
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            boolean r10 = r9 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r10 == 0) goto L33
            android.view.ViewGroup$MarginLayoutParams r9 = (android.view.ViewGroup.MarginLayoutParams) r9
            goto L34
        L33:
            r9 = 0
        L34:
            if (r9 == 0) goto L39
            int r9 = r9.topMargin
            goto L3a
        L39:
            r9 = 0
        L3a:
            android.view.ViewGroup$LayoutParams r8 = r8.getLayoutParams()
            boolean r10 = r8 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r10 == 0) goto L45
            android.view.ViewGroup$MarginLayoutParams r8 = (android.view.ViewGroup.MarginLayoutParams) r8
            goto L46
        L45:
            r8 = 0
        L46:
            if (r8 == 0) goto L4b
            int r8 = r8.bottomMargin
            goto L4c
        L4b:
            r8 = 0
        L4c:
            int r9 = r9 + r8
            int r7 = java.lang.Math.max(r7, r9)
            q8.n1 r8 = r1.f70235l0
            android.view.View r9 = r8.f30564d
            int r9 = r9.getHeight()
            int r9 = r9 + r7
            int r7 = p347qi.a.b(r4)
            int r9 = r9 - r7
            q8.Rd r7 = r1.f70238o0
            android.view.View r7 = r7.f30564d
            com.apple.android.music.common.views.CustomTextView r10 = r1.f70231h0
            com.apple.android.music.common.views.CustomTextView r12 = r1.f70227d0
            android.view.View r13 = r1.f70221X
            android.view.View r14 = r1.f70222Y
            com.google.android.material.card.MaterialCardView r15 = r1.f70234k0
            com.google.android.flexbox.FlexboxLayout r11 = r1.f70225b0
            r16 = 0
            com.apple.android.music.common.views.EditorsTextParagraph r2 = r1.f70229f0
            r17 = 1
            r3 = 8
            android.view.View[] r3 = new android.view.View[r3]
            r3[r16] = r13
            r3[r17] = r14
            r3[r6] = r15
            r13 = 3
            r3[r13] = r10
            r10 = 4
            r3[r10] = r7
            r7 = 5
            r3[r7] = r12
            r7 = 6
            r3[r7] = r11
            r7 = 7
            r3[r7] = r2
            r2 = 0
            float[] r7 = new float[r6]
            r7 = {x01bc: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ValueAnimator r7 = android.animation.ValueAnimator.ofFloat(r7)
            android.view.View r8 = r8.f30564d
            java.lang.String r10 = "ofFloat(...)"
            java.lang.String r11 = "getRoot(...)"
            android.view.View r12 = r1.f70233j0
            androidx.constraintlayout.widget.ConstraintLayout r13 = r1.f70232i0
            q8.t1 r14 = r1.f70236m0
            if (r20 == 0) goto L10b
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$c r4 = com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.HEIGHT_PROPERTY
            r5 = 2131363972(0x7f0a0884, float:1.8347768E38)
            java.lang.Object r5 = r13.getTag(r5)
            java.lang.String r15 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.l.e(r5, r15)
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            int[] r5 = new int[]{r9, r5}
            android.animation.ObjectAnimator r4 = android.animation.ObjectAnimator.ofInt(r13, r4, r5)
            o7.e0 r5 = new o7.e0
            r5.<init>(r3)
            r7.addUpdateListener(r5)
            android.util.Property r3 = android.view.View.TRANSLATION_Y
            r5 = r17
            float[] r9 = new float[r5]
            r9[r16] = r2
            android.animation.ObjectAnimator r9 = android.animation.ObjectAnimator.ofFloat(r8, r3, r9)
            android.view.View r13 = r14.f30564d
            float[] r15 = new float[r5]
            r15[r16] = r2
            android.animation.ObjectAnimator r5 = android.animation.ObjectAnimator.ofFloat(r13, r3, r15)
            if (r5 == 0) goto Le3
            goto Lef
        Le3:
            float[] r5 = new float[r6]
            r5 = {x01c4: FILL_ARRAY_DATA , data: [0, 0} // fill-array
            android.animation.ValueAnimator r5 = android.animation.ValueAnimator.ofFloat(r5)
            kotlin.jvm.internal.l.f(r5, r10)
        Lef:
            kotlin.jvm.internal.l.f(r8, r11)
            android.view.View r6 = r14.f30564d
            kotlin.jvm.internal.l.f(r6, r11)
            r15 = 1
            android.animation.ValueAnimator r6 = r0.createPlaybackButtonCrossFadeAnimation(r8, r6, r15)
            if (r12 == 0) goto L108
            float[] r8 = new float[r15]
            r8[r16] = r2
            android.animation.ObjectAnimator r11 = android.animation.ObjectAnimator.ofFloat(r12, r3, r8)
            goto L182
        L108:
            r11 = 0
            goto L182
        L10b:
            r15 = r17
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$c r2 = com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.HEIGHT_PROPERTY
            int r6 = r13.getHeight()
            int[] r6 = new int[]{r6, r9}
            android.animation.ObjectAnimator r2 = android.animation.ObjectAnimator.ofInt(r13, r2, r6)
            Gf.d r6 = new Gf.d
            r6.<init>(r3, r15)
            r7.addUpdateListener(r6)
            float r3 = (float) r5
            float r3 = r3 - r4
            float r4 = r8.getY()
            android.util.Property r5 = android.view.View.Y
            r6 = 2
            float[] r13 = new float[r6]
            r13[r16] = r4
            r13[r15] = r3
            android.animation.ObjectAnimator r13 = android.animation.ObjectAnimator.ofFloat(r8, r5, r13)
            r17 = r15
            android.view.View r15 = r14.f30564d
            r18 = r2
            float[] r2 = new float[r6]
            r2[r16] = r4
            r2[r17] = r3
            android.animation.ObjectAnimator r2 = android.animation.ObjectAnimator.ofFloat(r15, r5, r2)
            if (r2 == 0) goto L149
            goto L155
        L149:
            float[] r2 = new float[r6]
            r2 = {x01cc: FILL_ARRAY_DATA , data: [0, 0} // fill-array
            android.animation.ValueAnimator r2 = android.animation.ValueAnimator.ofFloat(r2)
            kotlin.jvm.internal.l.f(r2, r10)
        L155:
            kotlin.jvm.internal.l.f(r8, r11)
            android.view.View r3 = r14.f30564d
            kotlin.jvm.internal.l.f(r3, r11)
            r4 = r16
            android.animation.ValueAnimator r6 = r0.createPlaybackButtonCrossFadeAnimation(r8, r3, r4)
            if (r12 == 0) goto L17d
            float r3 = r12.getY()
            int r8 = r12.getHeight()
            int r9 = r9 - r8
            float r8 = (float) r9
            r9 = 2
            float[] r9 = new float[r9]
            r9[r4] = r3
            r17 = 1
            r9[r17] = r8
            android.animation.ObjectAnimator r11 = android.animation.ObjectAnimator.ofFloat(r12, r5, r9)
            goto L17e
        L17d:
            r11 = 0
        L17e:
            r5 = r2
            r9 = r13
            r4 = r18
        L182:
            android.animation.AnimatorSet r2 = new android.animation.AnimatorSet
            r2.<init>()
            android.animation.AnimatorSet$Builder r3 = r2.play(r4)
            android.animation.AnimatorSet$Builder r3 = r3.with(r7)
            android.animation.AnimatorSet$Builder r3 = r3.with(r9)
            android.animation.AnimatorSet$Builder r3 = r3.with(r5)
            android.animation.AnimatorSet$Builder r3 = r3.with(r6)
            if (r11 == 0) goto L1a0
            r3.with(r11)
        L1a0:
            if (r20 != 0) goto L1aa
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$t r3 = new com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$t
            r3.<init>(r1, r9, r5, r11)
            r2.addListener(r3)
        L1aa:
            r3 = r22
            r2.setDuration(r3)
            android.view.animation.PathInterpolator r1 = com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.HEADER_ANIMATION_INTERPOLATOR
            r2.setInterpolator(r1)
            r15 = 1
            r0.isHeaderAnimating = r15
            r2.start()
            return r2
    }

    public static /* synthetic */ android.animation.Animator animateNonUberHeader$default(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, boolean r1, p338q8.J3 r2, long r3, int r5, java.lang.Object r6) {
            r5 = r5 & 4
            if (r5 == 0) goto L6
            r3 = 250(0xfa, double:1.235E-321)
        L6:
            android.animation.Animator r0 = r0.animateNonUberHeader(r1, r2, r3)
            return r0
    }

    private static final void animateNonUberHeader$lambda$163(android.view.View[] r4, android.animation.ValueAnimator r5) {
            java.lang.String r0 = "animation"
            kotlin.jvm.internal.l.g(r5, r0)
            int r0 = r4.length
            r1 = 0
        L7:
            if (r1 >= r0) goto L17
            r2 = r4[r1]
            if (r2 == 0) goto L14
            float r3 = r5.getAnimatedFraction()
            r2.setAlpha(r3)
        L14:
            int r1 = r1 + 1
            goto L7
        L17:
            return
    }

    private static final void animateNonUberHeader$lambda$168(android.view.View[] r3, android.animation.ValueAnimator r4) {
            java.lang.String r0 = "animation"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 1
            float r0 = (float) r0
            float r4 = r4.getAnimatedFraction()
            float r0 = r0 - r4
            int r4 = r3.length
            r1 = 0
        Le:
            if (r1 >= r4) goto L1a
            r2 = r3[r1]
            if (r2 == 0) goto L17
            r2.setAlpha(r0)
        L17:
            int r1 = r1 + 1
            goto Le
        L1a:
            return
    }

    private final void animateSearchWidgetIcon(android.widget.ImageView r3, boolean r4) {
            r2 = this;
            android.graphics.drawable.Drawable r2 = r3.getDrawable()
            if (r4 == 0) goto La
            r4 = 2131231962(0x7f0804da, float:1.808002E38)
            goto Ld
        La:
            r4 = 2131231961(0x7f0804d9, float:1.8080018E38)
        Ld:
            boolean r0 = r2 instanceof android.graphics.drawable.AnimatedVectorDrawable
            if (r0 == 0) goto L22
            r0 = r2
            android.graphics.drawable.AnimatedVectorDrawable r0 = (android.graphics.drawable.AnimatedVectorDrawable) r0
            r0.start()
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$u r1 = new com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$u
            android.graphics.drawable.AnimatedVectorDrawable r2 = (android.graphics.drawable.AnimatedVectorDrawable) r2
            r1.<init>(r2, r3, r4)
            r0.registerAnimationCallback(r1)
            return
        L22:
            boolean r0 = r2 instanceof p451w5.d
            if (r0 == 0) goto L36
            r0 = r2
            w5.d r0 = (p451w5.d) r0
            r0.start()
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$v r1 = new com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$v
            w5.d r2 = (p451w5.d) r2
            r1.<init>(r2, r3, r4)
            r0.b(r1)
        L36:
            return
    }

    private final android.animation.Animator animateUberHeader(boolean r35, p338q8.M3 r36, long r37) {
            r34 = this;
            r0 = r34
            r1 = r36
            r9 = 2
            o7.A r12 = r0.callbacks
            android.view.View r12 = r12.i()
            if (r12 == 0) goto L2f1
            e.i r14 = r0.context
            int r14 = com.apple.android.music.utils.f1.d(r14)
            r15 = 2131362433(0x7f0a0281, float:1.8344646E38)
            android.view.View r15 = r12.findViewById(r15)
            int r16 = r15.getHeight()
            int r16 = r14 - r16
            r17 = 8
            int r2 = r16 / 2
            int r16 = r12.getHeight()
            r18 = 7
            android.view.ViewGroup$LayoutParams r3 = r12.getLayoutParams()
            r19 = 6
            boolean r4 = r3 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r4 == 0) goto L37
            android.view.ViewGroup$MarginLayoutParams r3 = (android.view.ViewGroup.MarginLayoutParams) r3
            goto L38
        L37:
            r3 = 0
        L38:
            if (r3 == 0) goto L3d
            int r3 = r3.topMargin
            goto L3e
        L3d:
            r3 = 0
        L3e:
            android.view.ViewGroup$LayoutParams r4 = r12.getLayoutParams()
            r20 = 5
            boolean r5 = r4 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r5 == 0) goto L4b
            android.view.ViewGroup$MarginLayoutParams r4 = (android.view.ViewGroup.MarginLayoutParams) r4
            goto L4c
        L4b:
            r4 = 0
        L4c:
            if (r4 == 0) goto L51
            int r4 = r4.bottomMargin
            goto L52
        L51:
            r4 = 0
        L52:
            int r3 = r3 + r4
            int r3 = r3 + r16
            int r3 = r3 - r14
            int r3 = r3 + r2
            q8.n1 r4 = r1.f70498n0
            android.view.View r4 = r4.f30564d
            int r4 = r4.getHeight()
            int r4 = r4 + r3
            q8.n1 r5 = r1.f70498n0
            r16 = 4
            android.view.View r6 = r5.f30564d
            r21 = 3
            java.lang.String r7 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r6, r7)
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            r22 = 0
            boolean r13 = r6 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r13 == 0) goto L7a
            android.view.ViewGroup$MarginLayoutParams r6 = (android.view.ViewGroup.MarginLayoutParams) r6
            goto L7c
        L7a:
            r6 = r22
        L7c:
            if (r6 == 0) goto L81
            int r6 = r6.bottomMargin
            goto L82
        L81:
            r6 = 0
        L82:
            int r4 = r4 + r6
            r6 = 2131363973(0x7f0a0885, float:1.834777E38)
            java.lang.Object r13 = r12.getTag(r6)
            if (r13 != 0) goto Lc1
            int r13 = r12.getPaddingLeft()
            r23 = 0
            int r11 = r12.getPaddingTop()
            r24 = 1
            int r10 = r12.getPaddingRight()
            r12.setPadding(r13, r11, r10, r2)
            android.view.ViewGroup$LayoutParams r10 = r12.getLayoutParams()
            if (r10 == 0) goto Lb9
            android.view.ViewGroup$MarginLayoutParams r10 = (android.view.ViewGroup.MarginLayoutParams) r10
            int r11 = r10.bottomMargin
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            r12.setTag(r6, r11)
            int r6 = r10.bottomMargin
            int r6 = r6 - r2
            r10.bottomMargin = r6
            r12.setLayoutParams(r10)
            goto Lc5
        Lb9:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"
            r0.<init>(r1)
            throw r0
        Lc1:
            r23 = 0
            r24 = 1
        Lc5:
            com.apple.android.music.common.views.CustomTextView r6 = r1.f70490f0
            com.apple.android.music.common.views.CustomTextView r10 = r1.f70486b0
            com.apple.android.music.common.CustomImageView r11 = r1.f70489e0
            android.view.TextureView r13 = r1.f70497m0
            r25 = r9
            android.view.View r9 = r1.f70493i0
            android.view.View r8 = r1.f70494j0
            r26 = r6
            android.view.View r6 = r1.f70496l0
            r27 = r6
            com.google.android.flexbox.FlexboxLayout r6 = r1.f70484Z
            r28 = r6
            com.apple.android.music.common.views.EditorsTextParagraph r6 = r1.f70488d0
            r29 = r6
            r30 = r8
            r6 = 9
            android.view.View[] r8 = new android.view.View[r6]
            r8[r23] = r11
            r8[r24] = r13
            r8[r25] = r9
            r8[r21] = r30
            r8[r16] = r27
            r8[r20] = r26
            r8[r19] = r10
            r8[r18] = r28
            r8[r17] = r29
            r9 = r25
            float[] r10 = new float[r9]
            r10 = {x02f4: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ValueAnimator r9 = android.animation.ValueAnimator.ofFloat(r10)
            boolean r10 = r0.isDarkArtwork()
            m7.f$b r10 = m7.f.b.a.a(r10)
            r11 = r24
            float r13 = (float) r11
            android.view.View r11 = r1.f30564d
            android.content.res.Resources r26 = r11.getResources()
            r27 = 0
            android.util.DisplayMetrics r6 = r26.getDisplayMetrics()
            float r6 = r6.density
            float r13 = r13 * r6
            int r6 = (int) r13
            android.content.Context r11 = r11.getContext()
            r13 = 2131099776(0x7f060080, float:1.7811915E38)
            int r11 = r11.getColor(r13)
            android.graphics.drawable.Drawable r13 = r15.getBackground()
            boolean r15 = r13 instanceof android.graphics.drawable.GradientDrawable
            if (r15 == 0) goto L135
            android.graphics.drawable.GradientDrawable r13 = (android.graphics.drawable.GradientDrawable) r13
            goto L137
        L135:
            r13 = r22
        L137:
            m7.f r15 = r0.getColorScheme()
            m7.d$a r15 = r15.c()
            r26 = r11
            r11 = 2131363446(0x7f0a0676, float:1.8346701E38)
            android.view.View r11 = r12.findViewById(r11)
            android.widget.ImageView r11 = (android.widget.ImageView) r11
            android.view.View r5 = r5.f30564d
            int r15 = r15.f65136b
            r22 = -1
            r28 = r15
            androidx.constraintlayout.widget.ConstraintLayout r15 = r1.f70491g0
            r29 = r14
            q8.t1 r14 = r1.f70499o0
            int r1 = r10.f65151a
            if (r35 == 0) goto L201
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$c r2 = com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.HEIGHT_PROPERTY
            r3 = 2131363972(0x7f0a0884, float:1.8347768E38)
            java.lang.Object r3 = r15.getTag(r3)
            r30 = r1
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.l.e(r3, r1)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r1 = r3.intValue()
            int[] r1 = new int[]{r4, r1}
            android.animation.ObjectAnimator r1 = android.animation.ObjectAnimator.ofInt(r15, r2, r1)
            o7.f0 r2 = new o7.f0
            r2.<init>(r8)
            r9.addUpdateListener(r2)
            android.util.Property r2 = android.view.View.TRANSLATION_Y
            r3 = 1
            float[] r4 = new float[r3]
            r4[r23] = r27
            android.animation.ObjectAnimator r4 = android.animation.ObjectAnimator.ofFloat(r5, r2, r4)
            android.view.View r8 = r14.f30564d
            float[] r15 = new float[r3]
            r15[r23] = r27
            android.animation.ObjectAnimator r8 = android.animation.ObjectAnimator.ofFloat(r8, r2, r15)
            kotlin.jvm.internal.l.f(r5, r7)
            android.view.View r14 = r14.f30564d
            kotlin.jvm.internal.l.f(r14, r7)
            android.animation.ValueAnimator r5 = r0.createPlaybackButtonCrossFadeAnimation(r5, r14, r3)
            android.animation.ArgbEvaluator r3 = new android.animation.ArgbEvaluator
            r3.<init>()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r30)
            java.lang.Integer r14 = java.lang.Integer.valueOf(r26)
            java.lang.Object[] r7 = new java.lang.Object[]{r7, r14}
            android.animation.ValueAnimator r3 = android.animation.ValueAnimator.ofObject(r3, r7)
            o7.g0 r7 = new o7.g0
            r7.<init>(r13)
            r3.addUpdateListener(r7)
            r7 = r23
            int[] r6 = new int[]{r6, r7}
            android.animation.ValueAnimator r6 = android.animation.ValueAnimator.ofInt(r6)
            o7.h0 r7 = new o7.h0
            r7.<init>(r13, r10)
            r6.addUpdateListener(r7)
            android.animation.ArgbEvaluator r7 = new android.animation.ArgbEvaluator
            r7.<init>()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r28)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r22)
            java.lang.Object[] r10 = new java.lang.Object[]{r10, r13}
            android.animation.ValueAnimator r7 = android.animation.ValueAnimator.ofObject(r7, r10)
            o7.i0 r10 = new o7.i0
            r10.<init>(r11)
            r7.addUpdateListener(r10)
            r11 = 1
            float[] r10 = new float[r11]
            r23 = 0
            r10[r23] = r27
            android.animation.ObjectAnimator r2 = android.animation.ObjectAnimator.ofFloat(r12, r2, r10)
            r12 = 2
            r23 = 0
            r24 = 1
            goto L2b6
        L201:
            r30 = r1
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$c r1 = com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.HEIGHT_PROPERTY
            r31 = r12
            int r12 = r15.getHeight()
            int[] r4 = new int[]{r12, r4}
            android.animation.ObjectAnimator r1 = android.animation.ObjectAnimator.ofInt(r15, r1, r4)
            o7.j0 r4 = new o7.j0
            r4.<init>(r8)
            r9.addUpdateListener(r4)
            float r4 = r5.getY()
            android.util.Property r8 = android.view.View.Y
            float r3 = (float) r3
            r12 = 2
            float[] r15 = new float[r12]
            r12 = 0
            r15[r12] = r4
            r24 = 1
            r15[r24] = r3
            android.animation.ObjectAnimator r15 = android.animation.ObjectAnimator.ofFloat(r5, r8, r15)
            r23 = r12
            android.view.View r12 = r14.f30564d
            r32 = r1
            r33 = r3
            r1 = 2
            float[] r3 = new float[r1]
            r3[r23] = r4
            r3[r24] = r33
            android.animation.ObjectAnimator r8 = android.animation.ObjectAnimator.ofFloat(r12, r8, r3)
            kotlin.jvm.internal.l.f(r5, r7)
            android.view.View r1 = r14.f30564d
            kotlin.jvm.internal.l.f(r1, r7)
            r12 = r23
            android.animation.ValueAnimator r5 = r0.createPlaybackButtonCrossFadeAnimation(r5, r1, r12)
            android.animation.ArgbEvaluator r1 = new android.animation.ArgbEvaluator
            r1.<init>()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r26)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r30)
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4}
            android.animation.ValueAnimator r3 = android.animation.ValueAnimator.ofObject(r1, r3)
            o7.k0 r1 = new o7.k0
            r1.<init>(r13, r10)
            r3.addUpdateListener(r1)
            int[] r1 = new int[]{r12, r6}
            android.animation.ValueAnimator r6 = android.animation.ValueAnimator.ofInt(r1)
            o7.l0 r1 = new o7.l0
            r1.<init>(r13, r10)
            r6.addUpdateListener(r1)
            android.animation.ArgbEvaluator r1 = new android.animation.ArgbEvaluator
            r1.<init>()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r22)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r28)
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r7}
            android.animation.ValueAnimator r7 = android.animation.ValueAnimator.ofObject(r1, r4)
            o7.m0 r1 = new o7.m0
            r1.<init>(r11)
            r7.addUpdateListener(r1)
            android.util.Property r1 = android.view.View.TRANSLATION_Y
            float r2 = (float) r2
            r4 = r29
            float r4 = (float) r4
            float r2 = r2 - r4
            r12 = 2
            float[] r4 = new float[r12]
            r23 = 0
            r4[r23] = r27
            r24 = 1
            r4[r24] = r2
            r2 = r31
            android.animation.ObjectAnimator r2 = android.animation.ObjectAnimator.ofFloat(r2, r1, r4)
            r4 = r15
            r1 = r32
        L2b6:
            android.animation.AnimatorSet r10 = new android.animation.AnimatorSet
            r10.<init>()
            r11 = 9
            android.animation.Animator[] r11 = new android.animation.Animator[r11]
            r11[r23] = r1
            r11[r24] = r9
            r11[r12] = r4
            r11[r21] = r8
            r11[r16] = r5
            r11[r20] = r3
            r11[r19] = r6
            r11[r18] = r7
            r11[r17] = r2
            r10.playTogether(r11)
            if (r35 != 0) goto L2e0
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$x r1 = new com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$x
            r2 = r36
            r1.<init>(r2, r4, r8)
            r10.addListener(r1)
        L2e0:
            r1 = r37
            r10.setDuration(r1)
            android.view.animation.PathInterpolator r1 = com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.HEADER_ANIMATION_INTERPOLATOR
            r10.setInterpolator(r1)
            r11 = 1
            r0.isHeaderAnimating = r11
            r10.start()
            return r10
        L2f1:
            r22 = 0
            return r22
    }

    public static /* synthetic */ android.animation.Animator animateUberHeader$default(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, boolean r1, p338q8.M3 r2, long r3, int r5, java.lang.Object r6) {
            r5 = r5 & 4
            if (r5 == 0) goto L6
            r3 = 250(0xfa, double:1.235E-321)
        L6:
            android.animation.Animator r0 = r0.animateUberHeader(r1, r2, r3)
            return r0
    }

    private static final void animateUberHeader$lambda$199$lambda$178(android.view.View[] r4, android.animation.ValueAnimator r5) {
            java.lang.String r0 = "animation"
            kotlin.jvm.internal.l.g(r5, r0)
            int r0 = r4.length
            r1 = 0
        L7:
            if (r1 >= r0) goto L15
            r2 = r4[r1]
            float r3 = r5.getAnimatedFraction()
            r2.setAlpha(r3)
            int r1 = r1 + 1
            goto L7
        L15:
            return
    }

    private static final void animateUberHeader$lambda$199$lambda$181$lambda$180(android.graphics.drawable.GradientDrawable r3, android.animation.ValueAnimator r4) {
            java.lang.String r0 = "animator"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.Object r0 = r4.getAnimatedValue()
            boolean r1 = r0 instanceof java.lang.Integer
            r2 = 0
            if (r1 == 0) goto L11
            java.lang.Integer r0 = (java.lang.Integer) r0
            goto L12
        L11:
            r0 = r2
        L12:
            if (r0 == 0) goto L2d
            int r0 = r0.intValue()
            if (r3 == 0) goto L1d
            r3.setColor(r0)
        L1d:
            float r4 = r4.getAnimatedFraction()
            r0 = 1065185444(0x3f7d70a4, float:0.99)
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 < 0) goto L2d
            if (r3 == 0) goto L2d
            r3.setColorFilter(r2)
        L2d:
            return
    }

    private static final void animateUberHeader$lambda$199$lambda$183$lambda$182(android.graphics.drawable.GradientDrawable r1, m7.f.b r2, android.animation.ValueAnimator r3) {
            java.lang.String r0 = "animator"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Object r3 = r3.getAnimatedValue()
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.l.e(r3, r0)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            if (r1 == 0) goto L1b
            int r2 = r2.f65152b
            r1.setStroke(r3, r2)
        L1b:
            return
    }

    private static final void animateUberHeader$lambda$199$lambda$186$lambda$185(android.widget.ImageView r1, android.animation.ValueAnimator r2) {
            java.lang.String r0 = "animator"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r2 = r2.getAnimatedValue()
            boolean r0 = r2 instanceof java.lang.Integer
            if (r0 == 0) goto L10
            java.lang.Integer r2 = (java.lang.Integer) r2
            goto L11
        L10:
            r2 = 0
        L11:
            if (r2 == 0) goto L20
            int r2 = r2.intValue()
            if (r1 == 0) goto L20
            android.content.res.ColorStateList r2 = android.content.res.ColorStateList.valueOf(r2)
            r1.setImageTintList(r2)
        L20:
            return
    }

    private static final void animateUberHeader$lambda$199$lambda$188(android.view.View[] r3, android.animation.ValueAnimator r4) {
            java.lang.String r0 = "animation"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 1
            float r0 = (float) r0
            float r4 = r4.getAnimatedFraction()
            float r0 = r0 - r4
            int r4 = r3.length
            r1 = 0
        Le:
            if (r1 >= r4) goto L18
            r2 = r3[r1]
            r2.setAlpha(r0)
            int r1 = r1 + 1
            goto Le
        L18:
            return
    }

    private static final void animateUberHeader$lambda$199$lambda$191$lambda$190(android.graphics.drawable.GradientDrawable r2, m7.f.b r3, android.animation.ValueAnimator r4) {
            java.lang.String r0 = "animator"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.Object r0 = r4.getAnimatedValue()
            boolean r1 = r0 instanceof java.lang.Integer
            if (r1 == 0) goto L10
            java.lang.Integer r0 = (java.lang.Integer) r0
            goto L11
        L10:
            r0 = 0
        L11:
            if (r0 == 0) goto L35
            int r0 = r0.intValue()
            if (r2 == 0) goto L1c
            r2.setColor(r0)
        L1c:
            float r4 = r4.getAnimatedFraction()
            r0 = 1008981770(0x3c23d70a, float:0.01)
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 < 0) goto L35
            if (r2 == 0) goto L35
            android.graphics.PorterDuffColorFilter r4 = new android.graphics.PorterDuffColorFilter
            int r0 = r3.f65151a
            android.graphics.PorterDuff$Mode r3 = r3.f65153c
            r4.<init>(r0, r3)
            r2.setColorFilter(r4)
        L35:
            return
    }

    private static final void animateUberHeader$lambda$199$lambda$193$lambda$192(android.graphics.drawable.GradientDrawable r1, m7.f.b r2, android.animation.ValueAnimator r3) {
            java.lang.String r0 = "animator"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Object r3 = r3.getAnimatedValue()
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.l.e(r3, r0)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            if (r1 == 0) goto L1b
            int r2 = r2.f65152b
            r1.setStroke(r3, r2)
        L1b:
            return
    }

    private static final void animateUberHeader$lambda$199$lambda$196$lambda$195(android.widget.ImageView r1, android.animation.ValueAnimator r2) {
            java.lang.String r0 = "animator"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r2 = r2.getAnimatedValue()
            boolean r0 = r2 instanceof java.lang.Integer
            if (r0 == 0) goto L10
            java.lang.Integer r2 = (java.lang.Integer) r2
            goto L11
        L10:
            r2 = 0
        L11:
            if (r2 == 0) goto L20
            int r2 = r2.intValue()
            if (r1 == 0) goto L20
            android.content.res.ColorStateList r2 = android.content.res.ColorStateList.valueOf(r2)
            r1.setImageTintList(r2)
        L20:
            return
    }

    public static /* synthetic */ void b(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.apple.android.music.mediaapi.models.Playlist r1, android.view.View r2) {
            addHeaderModel$lambda$28$lambda$22$lambda$21$lambda$15(r0, r1, r2)
            return
    }

    public static /* synthetic */ java.lang.Object b0(kotlin.jvm.internal.F r0, boolean r1, com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r2, boolean r3) {
            java.lang.Object r0 = animateHeader$lambda$159(r0, r1, r2, r3)
            return r0
    }

    public static /* synthetic */ void c(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, int r2, android.view.View r3) {
            addExtraSection$lambda$137$lambda$136$lambda$135$lambda$130$lambda$129$lambda$127(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ void c0(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, android.view.View r1) {
            addFooterModel$lambda$111$lambda$110$lambda$109$lambda$108(r0, r1)
            return
    }

    private final void centerViewInRemainingScreenSpace(android.view.View r9) {
            r8 = this;
            r0 = 2
            int[] r1 = new int[r0]
            r9.getLocationOnScreen(r1)
            r2 = 1
            r1 = r1[r2]
            e.i r2 = r8.context
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$y r3 = new com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$y
            r3.<init>(r2)
            androidx.lifecycle.d0 r4 = new androidx.lifecycle.d0
            kotlin.jvm.internal.H r5 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.MainActivityViewModel> r6 = com.apple.android.music.common.MainActivityViewModel.class
            vi.d r5 = r5.b(r6)
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$z r6 = new com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$z
            r6.<init>(r2)
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$A r7 = new com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$A
            r7.<init>(r2)
            r4.<init>(r5, r6, r3, r7)
            e.i r2 = r8.context
            android.content.res.Resources r2 = r2.getResources()
            r3 = 2131034119(0x7f050007, float:1.7678747E38)
            boolean r2 = r2.getBoolean(r3)
            r3 = 0
            if (r2 == 0) goto L4c
            com.apple.android.music.common.MainActivityViewModel r5 = centerViewInRemainingScreenSpace$lambda$105(r4)
            androidx.lifecycle.MutableLiveData r5 = r5.getLiveStatusBarHeight()
            java.lang.Object r5 = r5.getValue()
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto L4c
            int r5 = r5.intValue()
            goto L4d
        L4c:
            r5 = r3
        L4d:
            if (r2 == 0) goto L64
            com.apple.android.music.common.MainActivityViewModel r2 = centerViewInRemainingScreenSpace$lambda$105(r4)
            androidx.lifecycle.MutableLiveData r2 = r2.getLiveNavBarHeight()
            java.lang.Object r2 = r2.getValue()
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto L64
            int r2 = r2.intValue()
            goto L65
        L64:
            r2 = r3
        L65:
            e.i r6 = r8.context
            android.content.res.Resources r6 = r6.getResources()
            android.util.DisplayMetrics r6 = r6.getDisplayMetrics()
            int r6 = r6.heightPixels
            int r6 = r6 + r5
            int r6 = r6 + r2
            com.apple.android.music.common.MainActivityViewModel r5 = centerViewInRemainingScreenSpace$lambda$105(r4)
            androidx.lifecycle.MutableLiveData r5 = r5.getLiveNavTabsHeight()
            java.lang.Object r5 = r5.getValue()
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto L88
            int r5 = r5.intValue()
            goto L89
        L88:
            r5 = r3
        L89:
            int r2 = r2 + r5
            com.apple.android.music.common.MainActivityViewModel r4 = centerViewInRemainingScreenSpace$lambda$105(r4)
            androidx.lifecycle.MutableLiveData r4 = r4.getLiveMiniPlayerHeight()
            java.lang.Object r4 = r4.getValue()
            java.lang.Integer r4 = (java.lang.Integer) r4
            if (r4 == 0) goto L9e
            int r3 = r4.intValue()
        L9e:
            int r2 = r2 + r3
            e.i r3 = r8.context
            android.content.res.Resources r3 = r3.getResources()
            r4 = 2131165606(0x7f0701a6, float:1.7945434E38)
            int r3 = r3.getDimensionPixelSize(r4)
            android.view.ViewGroup$LayoutParams r4 = r9.getLayoutParams()
            if (r4 == 0) goto Ldf
            int r6 = r6 - r1
            int r6 = r6 - r3
            int r1 = r8.softKeyboardVisibleHeight
            int r1 = java.lang.Math.max(r1, r2)
            int r6 = r6 - r1
            r9.getHeight()
            int r1 = r9.getHeight()
            if (r6 <= r1) goto Lc5
            goto Ld9
        Lc5:
            int r1 = r9.getHeight()
            e.i r8 = r8.context
            android.content.res.Resources r8 = r8.getResources()
            r2 = 2131166635(0x7f0705ab, float:1.794752E38)
            int r8 = r8.getDimensionPixelSize(r2)
            int r8 = r8 * r0
            int r6 = r8 + r1
        Ld9:
            r4.height = r6
            r9.setLayoutParams(r4)
            return
        Ldf:
            java.lang.NullPointerException r8 = new java.lang.NullPointerException
            java.lang.String r9 = "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"
            r8.<init>(r9)
            throw r8
    }

    private static final com.apple.android.music.common.MainActivityViewModel centerViewInRemainingScreenSpace$lambda$105(p020ai.k<com.apple.android.music.common.MainActivityViewModel> r0) {
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.MainActivityViewModel r0 = (com.apple.android.music.common.MainActivityViewModel) r0
            return r0
    }

    private final void checkPendingRestoreHeader(com.airbnb.epoxy.AbstractC3245w<?> r7, androidx.databinding.ViewDataBinding r8) {
            r6 = this;
            kotlin.Pair<java.lang.Long, java.lang.Boolean> r0 = r6.mPendingRestorePropertiesHeader
            if (r0 == 0) goto L27
            java.lang.Object r0 = r0.getSecond()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            kotlin.Pair<java.lang.Long, java.lang.Boolean> r1 = r6.mPendingRestorePropertiesHeader
            if (r1 == 0) goto L27
            long r2 = r7.f37592a
            java.lang.Object r7 = r1.getFirst()
            java.lang.Number r7 = (java.lang.Number) r7
            long r4 = r7.longValue()
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 != 0) goto L27
            r1 = 1
            r6.animateHeader(r0, r1, r8)
        L27:
            return
    }

    private final void createAndAssignMotionManager(android.view.TextureView r8, java.lang.String r9, java.lang.String r10) {
            r7 = this;
            android.view.TextureView$SurfaceTextureListener r0 = r8.getSurfaceTextureListener()
            boolean r1 = r0 instanceof Y7.d
            if (r1 == 0) goto Lb
            Y7.d r0 = (Y7.d) r0
            goto Lc
        Lb:
            r0 = 0
        Lc:
            if (r0 == 0) goto L11
            r0.e()
        L11:
            Y7.d r1 = new Y7.d
            Y7.b r3 = r7.mMotionMgrRegistry
            r6 = 52
            r4 = 0
            r2 = r9
            r5 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            int r7 = r8.getWidth()
            if (r7 <= 0) goto L3e
            int r7 = r8.getHeight()
            if (r7 <= 0) goto L3e
            int r7 = r8.getWidth()
            int r9 = r8.getHeight()
            r1.f(r7, r9)
            android.graphics.SurfaceTexture r7 = r8.getSurfaceTexture()
            if (r7 == 0) goto L6d
            r1.d(r7)
            goto L6d
        L3e:
            boolean r7 = r8.isLaidOut()
            if (r7 == 0) goto L65
            boolean r7 = r8.isLayoutRequested()
            if (r7 != 0) goto L65
            android.view.TextureView$SurfaceTextureListener r7 = r8.getSurfaceTextureListener()
            if (r7 != r1) goto L6d
            int r7 = r8.getWidth()
            int r9 = r8.getHeight()
            r1.f(r7, r9)
            android.graphics.SurfaceTexture r7 = r8.getSurfaceTexture()
            if (r7 == 0) goto L6d
            r1.d(r7)
            goto L6d
        L65:
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$B r7 = new com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$B
            r7.<init>(r8, r1)
            r8.addOnLayoutChangeListener(r7)
        L6d:
            r8.setSurfaceTextureListener(r1)
            return
    }

    private final void createArtworkRecipeCover(com.apple.android.music.mediaapi.models.Playlist r23, com.apple.android.music.model.CoverArtworkRecipe r24) {
            r22 = this;
            r0 = r22
            r1 = 0
            if (r24 != 0) goto L2d
            java.util.Map r2 = r23.getRelationships()
            if (r2 == 0) goto L22
            java.lang.String r3 = "tracks"
            java.lang.Object r2 = r2.get(r3)
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
            if (r2 == 0) goto L22
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r2.getEntities()
            if (r2 == 0) goto L22
            java.lang.Object r2 = p042bi.n.S(r2)
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            goto L23
        L22:
            r2 = r1
        L23:
            if (r2 == 0) goto L2b
            java.util.List r2 = p277n7.a.b(r2)
        L29:
            r6 = r2
            goto L6a
        L2b:
            r6 = r1
            goto L6a
        L2d:
            com.apple.android.music.model.ColorInfo r2 = r24.getColorInfo()
            if (r2 == 0) goto L38
            java.lang.String r2 = r2.getColor1()
            goto L39
        L38:
            r2 = r1
        L39:
            com.apple.android.music.model.ColorInfo r3 = r24.getColorInfo()
            if (r3 == 0) goto L44
            java.lang.String r3 = r3.getColor2()
            goto L45
        L44:
            r3 = r1
        L45:
            com.apple.android.music.model.ColorInfo r4 = r24.getColorInfo()
            if (r4 == 0) goto L50
            java.lang.String r4 = r4.getColor3()
            goto L51
        L50:
            r4 = r1
        L51:
            com.apple.android.music.model.ColorInfo r5 = r24.getColorInfo()
            if (r5 == 0) goto L5c
            java.lang.String r5 = r5.getColor4()
            goto L5d
        L5c:
            r5 = r1
        L5d:
            java.lang.String[] r2 = new java.lang.String[]{r2, r3, r4, r5}
            java.util.ArrayList r2 = p042bi.o.v(r2)
            java.util.ArrayList r2 = p042bi.v.Z(r2)
            goto L29
        L6a:
            Nj.r0 r2 = r0.recipeCoverBitmapCreationJob
            if (r2 == 0) goto L76
            boolean r2 = r2.z()
            if (r2 != 0) goto L76
            goto L15f
        L76:
            if (r6 == 0) goto L15f
            fc.d r11 = new fc.d
            e.i r2 = r0.context
            r3 = 6
            r14 = 0
            r11.<init>(r2, r1, r3, r14)
            r11.setIncomingColors(r6)
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r23.getAttributes()
            if (r2 == 0) goto L90
            java.lang.String r2 = r2.getName()
            r4 = r2
            goto L91
        L90:
            r4 = r1
        L91:
            n7.a$b r2 = n7.a.b.EXPRESSION_9
            int r5 = r2.a()
            n7.a$a r3 = new n7.a$a
            r2 = -1
            java.lang.Integer r7 = java.lang.Integer.valueOf(r2)
            r10 = 0
            r12 = 0
            r8 = 0
            r9 = 0
            r13 = 880(0x370, float:1.233E-42)
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r2 = 3
            r4 = 1
            if (r24 != 0) goto Lf7
            com.apple.android.music.model.CoverArtworkRecipe r15 = new com.apple.android.music.model.CoverArtworkRecipe
            java.lang.Integer r17 = java.lang.Integer.valueOf(r5)
            com.apple.android.music.model.ColorInfo r5 = new com.apple.android.music.model.ColorInfo
            java.lang.Object r8 = r6.get(r14)
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r9 = r6.get(r4)
            java.lang.String r9 = (java.lang.String) r9
            r10 = 2
            java.lang.Object r10 = r6.get(r10)
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r6 = r6.get(r2)
            java.lang.String r6 = (java.lang.String) r6
            r5.<init>(r8, r9, r10, r6)
            r6 = 16777215(0xffffff, float:2.3509886E-38)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r6, r4)
            java.lang.String r8 = "#%06X"
            java.lang.String r19 = java.lang.String.format(r8, r6)
            r21 = 0
            r16 = 0
            r20 = 1
            r18 = r5
            r15.<init>(r16, r17, r18, r19, r20, r21)
            o7.A r5 = r0.callbacks
            r5.l(r15)
            r15.toString()
        Lf7:
            e.i r5 = r0.context
            android.view.LayoutInflater r5 = android.view.LayoutInflater.from(r5)
            q8.W2 r6 = androidx.databinding.g.f30585b
            r8 = 2131558887(0x7f0d01e7, float:1.8743102E38)
            androidx.databinding.ViewDataBinding r5 = androidx.databinding.g.d(r5, r8, r1, r14, r6)
            q8.E2 r5 = (p338q8.E2) r5
            androidx.compose.ui.platform.ComposeView r6 = r5.f69840b0
            p1.i1$a r8 = p1.i1.a.f67930a
            r6.setViewCompositionStrategy(r8)
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$D r8 = new com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$D
            r8.<init>(r3)
            H0.h r9 = new H0.h
            r10 = -944378457(0xffffffffc7b5eda7, float:-93147.305)
            r9.<init>(r10, r8, r4)
            r6.setContent(r9)
            androidx.compose.ui.platform.ComposeView r6 = r5.f69840b0
            r6.setVisibility(r14)
            r5.r0(r7)
            java.lang.String r3 = r3.f65764a
            r5.setTitle(r3)
            r5.n()
            o7.A r3 = r0.callbacks
            androidx.lifecycle.C r3 = r3.getViewLifecycleOwner()
            androidx.lifecycle.x r3 = E.a.g(r3)
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$C r6 = new com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$C
            r6.<init>(r11, r5, r0, r1)
            Nj.J0 r2 = Nj.C1699g.c(r3, r1, r1, r6, r2)
            r0.recipeCoverBitmapCreationJob = r2
            r2 = 0
            android.view.View r3 = r5.f30564d
            r3.setAlpha(r2)
            o7.A r0 = r0.callbacks
            android.view.View r0 = r0.getRoot()
            boolean r2 = r0 instanceof android.view.ViewGroup
            if (r2 == 0) goto L157
            r1 = r0
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
        L157:
            if (r1 == 0) goto L15c
            r1.addView(r3)
        L15c:
            r11.j(r4)
        L15f:
            return
    }

    public static /* synthetic */ void createArtworkRecipeCover$default(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.apple.android.music.mediaapi.models.Playlist r1, com.apple.android.music.model.CoverArtworkRecipe r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r0.createArtworkRecipeCover(r1, r2)
            return
    }

    private final android.view.View.OnClickListener createPlaybackButtonClickListener(boolean r2) {
            r1 = this;
            o7.W r0 = new o7.W
            r0.<init>(r1, r2)
            return r0
    }

    private static final void createPlaybackButtonClickListener$lambda$205(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r28, boolean r29, android.view.View r30) {
            r0 = r28
            boolean r1 = r0.hasNoSearchResults
            if (r1 == 0) goto L8
            goto Ld8
        L8:
            o7.A r1 = r0.callbacks
            java.util.List r1 = r1.getSearchResultItems()
            boolean r2 = r0.isInSearchMode
            if (r2 == 0) goto Lc8
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            if (r2 == 0) goto Lc8
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L1f
            goto Lc8
        L1f:
            o7.E r2 = r0.playlistPageViewController
            kotlin.jvm.internal.l.d(r30)
            android.os.Bundle r3 = r0.arguments
            com.apple.android.music.mediaapi.models.Playlist r0 = r0.playlist
            if (r29 == 0) goto L2b
            goto L2c
        L2b:
            r0 = 0
        L2c:
            r2.getClass()
            java.lang.String r4 = "item"
            kotlin.jvm.internal.l.g(r1, r4)
            int r4 = r30.getId()
            r5 = 2131362216(0x7f0a01a8, float:1.8344206E38)
            java.lang.String r6 = "getContext(...)"
            r7 = 0
            if (r4 == r5) goto L96
            int r4 = r30.getId()
            r5 = 2131362219(0x7f0a01ab, float:1.8344212E38)
            if (r4 == r5) goto L96
            int r4 = r30.getId()
            r5 = 2131362217(0x7f0a01a9, float:1.8344208E38)
            if (r4 != r5) goto L53
            goto L96
        L53:
            int r4 = r30.getId()
            r5 = 2131362221(0x7f0a01ad, float:1.8344216E38)
            if (r4 == r5) goto L6e
            int r4 = r30.getId()
            r5 = 2131362223(0x7f0a01af, float:1.834422E38)
            if (r4 == r5) goto L6e
            int r4 = r30.getId()
            r5 = 2131362222(0x7f0a01ae, float:1.8344218E38)
            if (r4 != r5) goto Ld8
        L6e:
            p7.a r8 = new p7.a
            java.util.Collection r1 = (java.util.Collection) r1
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = new com.apple.android.music.mediaapi.models.MediaEntity[r7]
            java.lang.Object[] r1 = r1.toArray(r4)
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r1
            r8.<init>(r1, r3, r0)
            com.apple.android.music.model.CollectionItemView r9 = r8.getItemAtIndex(r7)
            com.apple.android.music.common.activity.BaseActivity r12 = r2.K()
            kotlin.jvm.internal.l.f(r12, r6)
            android.util.Pair[] r15 = new android.util.Pair[r7]
            r13 = 0
            r17 = 256(0x100, float:3.59E-43)
            r10 = 1
            r11 = 0
            r14 = 0
            r16 = 0
            com.apple.android.music.player.L0.y(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            return
        L96:
            p7.a r4 = new p7.a
            java.util.Collection r1 = (java.util.Collection) r1
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = new com.apple.android.music.mediaapi.models.MediaEntity[r7]
            java.lang.Object[] r1 = r1.toArray(r5)
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r1
            r4.<init>(r1, r3, r0)
            com.apple.android.music.model.CollectionItemView r19 = r4.getItemAtIndex(r7)
            com.apple.android.music.common.activity.BaseActivity r0 = r2.K()
            kotlin.jvm.internal.l.f(r0, r6)
            android.util.Pair[] r1 = new android.util.Pair[r7]
            r23 = 0
            r27 = 256(0x100, float:3.59E-43)
            r20 = 0
            r21 = 1
            r24 = 0
            r26 = 0
            r22 = r0
            r25 = r1
            r18 = r4
            com.apple.android.music.player.L0.y(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            return
        Lc8:
            com.apple.android.music.mediaapi.models.Playlist r1 = r0.playlist
            if (r1 == 0) goto Ld8
            o7.E r2 = r0.playlistPageViewController
            kotlin.jvm.internal.l.d(r30)
            android.os.Bundle r0 = r0.arguments
            r3 = r30
            r2.J0(r1, r3, r0)
        Ld8:
            return
    }

    private final android.animation.ValueAnimator createPlaybackButtonCrossFadeAnimation(android.view.View r3, android.view.View r4, boolean r5) {
            r2 = this;
            r0 = 2
            float[] r0 = new float[r0]
            r0 = {x001c: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ValueAnimator r0 = android.animation.ValueAnimator.ofFloat(r0)
            o7.V r1 = new o7.V
            r1.<init>(r4, r3, r5)
            r0.addUpdateListener(r1)
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$E r1 = new com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$E
            r1.<init>(r2, r3, r4, r5)
            r0.addListener(r1)
            return r0
    }

    private static final void createPlaybackButtonCrossFadeAnimation$lambda$209$lambda$208(boolean r2, android.view.View r3, android.view.View r4, android.animation.ValueAnimator r5) {
            java.lang.String r0 = "animation"
            kotlin.jvm.internal.l.g(r5, r0)
            r0 = 1
            float r0 = (float) r0
            float r1 = r5.getAnimatedFraction()
            float r0 = r0 - r1
            if (r2 == 0) goto L19
            r3.setAlpha(r0)
            float r2 = r5.getAnimatedFraction()
            r4.setAlpha(r2)
            return
        L19:
            float r2 = r5.getAnimatedFraction()
            r3.setAlpha(r2)
            r4.setAlpha(r0)
            return
    }

    public static /* synthetic */ void d(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, android.view.View r2) {
            addFooterModel$lambda$118$lambda$117$lambda$116$lambda$115$lambda$114(r0, r1, r2)
            return
    }

    public static /* synthetic */ void d0(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, int r2, com.apple.android.music.mediaapi.models.Playlist r3, com.apple.android.music.Q0 r4, com.airbnb.epoxy.AbstractC3235l.a r5, int r6) {
            addFooterModel$lambda$118$lambda$117$lambda$116(r0, r1, r2, r3, r4, r5, r6)
            return
    }

    public static /* synthetic */ void e(android.graphics.drawable.GradientDrawable r0, m7.f.b r1, android.animation.ValueAnimator r2) {
            animateUberHeader$lambda$199$lambda$191$lambda$190(r0, r1, r2)
            return
    }

    public static /* synthetic */ void e0(int r0, com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, p337q7.e r3, q7.d.a r4, android.view.View r5, int r6) {
            addTrackModel$lambda$91$lambda$87(r0, r1, r2, r3, r4, r5, r6)
            return
    }

    public static /* synthetic */ boolean f(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, int r2, android.view.View r3) {
            boolean r0 = addExtraSection$lambda$137$lambda$136$lambda$135$lambda$130$lambda$129$lambda$128(r0, r1, r2, r3)
            return r0
    }

    public static /* synthetic */ void f0(com.apple.android.music.K r0, com.airbnb.epoxy.AbstractC3235l.a r1) {
            addHeaderModel$lambda$53$lambda$52(r0, r1)
            return
    }

    public static /* synthetic */ void g(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.apple.android.music.mediaapi.models.Playlist r1, android.view.View r2) {
            addHeaderModel$lambda$28$lambda$22$lambda$21$lambda$16(r0, r1, r2)
            return
    }

    public static /* synthetic */ kotlin.Unit g0(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, android.widget.ImageView r1, boolean r2, java.lang.Throwable r3) {
            kotlin.Unit r0 = animateHeader$lambda$159$lambda$158$lambda$157(r0, r1, r2, r3)
            return r0
    }

    private final int getArtworkBGColor() {
            r0 = this;
            m7.f r0 = r0.getColorScheme()
            int r0 = r0.b()
            return r0
    }

    private final p258m7.f getArtworkColorScheme() {
            r0 = this;
            o7.A r0 = r0.callbacks
            com.apple.android.music.collection.mediaapi.viewmodel.g r0 = r0.j()
            m7.f r0 = r0.getArtworkColorScheme()
            if (r0 != 0) goto L12
            int r0 = p258m7.f.f65148k
            m7.f r0 = m7.f.a.d()
        L12:
            return r0
    }

    public static /* synthetic */ android.graphics.Bitmap getBitmapFromLayoutWithComposeView$default(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, android.view.ViewGroup r1, int r2, int r3, android.graphics.Bitmap r4, int r5, java.lang.Object r6) {
            r5 = r5 & 8
            if (r5 == 0) goto L5
            r4 = 0
        L5:
            android.graphics.Bitmap r0 = r0.getBitmapFromLayoutWithComposeView(r1, r2, r3, r4)
            return r0
    }

    private final p258m7.f getColorScheme() {
            r0 = this;
            o7.A r0 = r0.callbacks
            com.apple.android.music.collection.mediaapi.viewmodel.g r0 = r0.j()
            m7.f r0 = r0.getColorScheme()
            if (r0 != 0) goto L12
            int r0 = p258m7.f.f65148k
            m7.f r0 = m7.f.a.d()
        L12:
            return r0
    }

    private final java.util.Set<java.lang.Integer> getIndexesMapForItem(com.apple.android.music.mediaapi.models.MediaEntity r3) {
            r2 = this;
            java.lang.String r3 = r3.getId()
            r0 = 0
            if (r3 == 0) goto L28
            com.apple.android.music.mediaapi.models.Playlist r2 = r2.playlist
            if (r2 == 0) goto L28
            java.util.Map r2 = r2.getRelationships()
            if (r2 == 0) goto L28
            java.lang.String r1 = "tracks"
            java.lang.Object r2 = r2.get(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
            if (r2 == 0) goto L28
            java.util.Map r2 = r2.getIdsToIndex()
            if (r2 == 0) goto L28
            java.lang.Object r2 = r2.get(r3)
            java.util.Set r2 = (java.util.Set) r2
            return r2
        L28:
            return r0
    }

    private final int getItemIndexWithFormerIds(com.apple.android.music.mediaapi.models.MediaEntity r7) {
            r6 = this;
            com.apple.android.music.mediaapi.models.internals.Meta r0 = r7.getMeta()
            if (r0 == 0) goto L50
            java.lang.String[] r0 = r0.getFormerIds()
            if (r0 == 0) goto L50
            int r1 = r0.length
            r2 = 0
        Le:
            if (r2 >= r1) goto L5e
            r3 = r0[r2]
            com.apple.android.music.mediaapi.models.Playlist r4 = r6.playlist
            if (r4 == 0) goto L33
            java.util.Map r4 = r4.getRelationships()
            if (r4 == 0) goto L33
            java.lang.String r5 = "tracks"
            java.lang.Object r4 = r4.get(r5)
            com.apple.android.music.mediaapi.models.internals.Relationship r4 = (com.apple.android.music.mediaapi.models.internals.Relationship) r4
            if (r4 == 0) goto L33
            java.util.Map r4 = r4.getIdsToIndex()
            if (r4 == 0) goto L33
            java.lang.Object r3 = r4.get(r3)
            java.util.Set r3 = (java.util.Set) r3
            goto L34
        L33:
            r3 = 0
        L34:
            r4 = r3
            java.util.Collection r4 = (java.util.Collection) r4
            if (r4 == 0) goto L4d
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L40
            goto L4d
        L40:
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.lang.Object r6 = p042bi.v.a0(r3)
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            return r6
        L4d:
            int r2 = r2 + 1
            goto Le
        L50:
            r7.getId()
            r7.getTitle()
            java.lang.Throwable r6 = new java.lang.Throwable
            r6.<init>()
            r6.fillInStackTrace()
        L5e:
            r7.getId()
            r7.getTitle()
            java.lang.Throwable r6 = new java.lang.Throwable
            r6.<init>()
            r6.fillInStackTrace()
            r6 = -1
            return r6
    }

    private final java.lang.String getMotionAssetUrl(com.apple.android.music.model.ArtworkVariantType r3, java.lang.String r4, com.apple.android.music.mediaapi.models.internals.EditorialVideo r5, boolean r6) {
            r2 = this;
            mb.a r0 = p080dc.d.a()
            e.i r1 = r2.context
            boolean r0 = r0.g(r1)
            r1 = 0
            if (r0 == 0) goto L47
            if (r6 != 0) goto L10
            goto L47
        L10:
            com.apple.android.music.mediaapi.models.Playlist r2 = r2.playlist
            boolean r6 = r2 instanceof com.apple.android.music.mediaapi.models.LibraryPlaylist
            if (r6 == 0) goto L3a
            com.apple.android.music.model.ArtworkVariantType r0 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT_MOTION
            if (r3 == r0) goto L1e
            com.apple.android.music.model.ArtworkVariantType r0 = com.apple.android.music.model.ArtworkVariantType.MOTION
            if (r3 != r0) goto L3a
        L1e:
            if (r2 == 0) goto L2b
            java.lang.Long r2 = r2.getPersistentId()
            if (r2 == 0) goto L2b
            long r5 = r2.longValue()
            goto L2d
        L2b:
            r5 = 0
        L2d:
            java.lang.String r2 = com.apple.android.music.common.N.q(r5, r4, r3)
            if (r2 == 0) goto L47
            i7.j r3 = p179i7.j.INSTANCE
            java.lang.String r2 = r3.q(r2)
            return r2
        L3a:
            if (r6 == 0) goto L40
            java.util.Objects.toString(r3)
            return r1
        L40:
            if (r5 == 0) goto L47
            java.lang.String r2 = r5.getHlsVideoUrl()
            return r2
        L47:
            return r1
    }

    private final java.lang.String getNotes() {
            r2 = this;
            com.apple.android.music.mediaapi.models.Playlist r0 = r2.playlist
            r1 = 0
            if (r0 == 0) goto L16
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto L16
            com.apple.android.music.mediaapi.models.internals.Description r0 = r0.getDescription()
            if (r0 == 0) goto L16
            java.lang.String r0 = r0.getStandard()
            goto L17
        L16:
            r0 = r1
        L17:
            if (r0 == 0) goto L2f
            com.apple.android.music.mediaapi.models.Playlist r2 = r2.playlist
            if (r2 == 0) goto L2e
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r2.getAttributes()
            if (r2 == 0) goto L2e
            com.apple.android.music.mediaapi.models.internals.Description r2 = r2.getDescription()
            if (r2 == 0) goto L2e
            java.lang.String r2 = r2.getStandard()
            return r2
        L2e:
            return r1
        L2f:
            com.apple.android.music.mediaapi.models.Playlist r0 = r2.playlist
            if (r0 == 0) goto L44
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto L44
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r0 = r0.getEditorialNotes()
            if (r0 == 0) goto L44
            java.lang.String r0 = r0.getStandard()
            goto L45
        L44:
            r0 = r1
        L45:
            if (r0 == 0) goto L5d
            com.apple.android.music.mediaapi.models.Playlist r2 = r2.playlist
            if (r2 == 0) goto L5c
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r2.getAttributes()
            if (r2 == 0) goto L5c
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r2 = r2.getEditorialNotes()
            if (r2 == 0) goto L5c
            java.lang.String r2 = r2.getStandard()
            return r2
        L5c:
            return r1
        L5d:
            com.apple.android.music.mediaapi.models.Playlist r2 = r2.playlist
            if (r2 == 0) goto L72
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r2.getAttributes()
            if (r2 == 0) goto L72
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r2 = r2.getEditorialNotes()
            if (r2 == 0) goto L72
            java.lang.String r2 = r2.getShort()
            return r2
        L72:
            return r1
    }

    private final long getPlaylistDurationInMillis() {
            r8 = this;
            com.apple.android.music.mediaapi.models.Playlist r0 = r8.playlist
            r1 = 0
            java.lang.String r2 = "tracks"
            if (r0 == 0) goto L21
            java.util.Map r0 = r0.getRelationships()
            if (r0 == 0) goto L21
            java.lang.Object r0 = r0.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            if (r0 == 0) goto L21
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getEntities()
            if (r0 == 0) goto L21
            int r0 = r0.length
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L22
        L21:
            r0 = r1
        L22:
            com.apple.android.music.mediaapi.models.Playlist r3 = r8.playlist
            if (r3 == 0) goto L30
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r3.getAttributes()
            if (r3 == 0) goto L30
            java.lang.Integer r1 = r3.getTrackCount()
        L30:
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            r3 = 1
            if (r0 == 0) goto L52
            boolean r0 = r8.isUserPlaylistAndEditable
            if (r0 != 0) goto L52
            com.apple.android.music.mediaapi.models.Playlist r8 = r8.playlist
            if (r8 == 0) goto L51
            com.apple.android.music.mediaapi.models.internals.Attributes r8 = r8.getAttributes()
            if (r8 == 0) goto L51
            java.lang.Long r8 = r8.getDurationInMillis()
            if (r8 == 0) goto L51
            long r0 = r8.longValue()
            return r0
        L51:
            return r3
        L52:
            com.apple.android.music.mediaapi.models.Playlist r8 = r8.playlist
            if (r8 == 0) goto L8a
            java.util.Map r8 = r8.getRelationships()
            if (r8 == 0) goto L8a
            java.lang.Object r8 = r8.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r8 = (com.apple.android.music.mediaapi.models.internals.Relationship) r8
            if (r8 == 0) goto L8a
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = r8.getEntities()
            if (r8 == 0) goto L8a
            int r0 = r8.length
            r1 = 0
            r3 = 0
            r4 = r1
        L6f:
            if (r3 >= r0) goto L89
            r6 = r8[r3]
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r6.getAttributes()
            if (r6 == 0) goto L84
            java.lang.Long r6 = r6.getDurationInMillis()
            if (r6 == 0) goto L84
            long r6 = r6.longValue()
            goto L85
        L84:
            r6 = r1
        L85:
            long r4 = r4 + r6
            int r3 = r3 + 1
            goto L6f
        L89:
            return r4
        L8a:
            return r3
    }

    private final int getPlaylistItemIndex(com.apple.android.music.mediaapi.models.MediaEntity r3) {
            r2 = this;
            if (r3 == 0) goto L5
            r3.getTitle()
        L5:
            if (r3 == 0) goto La
            r3.getId()
        La:
            if (r3 == 0) goto L15
            com.apple.android.music.mediaapi.models.internals.Meta r0 = r3.getMeta()
            if (r0 == 0) goto L15
            r0.getFormerIds()
        L15:
            if (r3 == 0) goto L39
            java.util.Set r0 = r2.getIndexesMapForItem(r3)
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            if (r1 == 0) goto L34
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L27
            goto L34
        L27:
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.lang.Object r2 = p042bi.v.a0(r0)
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            return r2
        L34:
            int r2 = r2.getItemIndexWithFormerIds(r3)
            return r2
        L39:
            C3.C0993k.e()
            r2 = -1
            return r2
    }

    private final java.util.List<p020ai.u<java.lang.String, java.lang.String, java.lang.String>> getProfileImageAttributes(com.apple.android.music.mediaapi.models.internals.Relationship r10) {
            r9 = this;
            Ck.p r9 = new Ck.p
            r0 = 6
            r9.<init>(r0)
            ai.t r9 = p020ai.l.b(r9)
            r0 = 0
            if (r10 == 0) goto Lc2
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r10.getEntities()
            r2 = 0
            if (r1 == 0) goto L40
            int r1 = r1.length
            r3 = 1
            if (r1 != r3) goto L40
            com.apple.android.music.mediaapi.models.MediaEntity[] r10 = r10.getEntities()
            if (r10 == 0) goto Lc2
            java.lang.Object r10 = p042bi.n.W(r2, r10)
            com.apple.android.music.mediaapi.models.MediaEntity r10 = (com.apple.android.music.mediaapi.models.MediaEntity) r10
            if (r10 == 0) goto Lc2
            java.util.List r1 = getProfileImageAttributes$lambda$71(r9)
            ai.u r2 = new ai.u
            java.lang.String r3 = r10.getTitle()
            java.lang.String r4 = r10.getImageUrl()
            java.lang.String r10 = r10.getArtworkBGColor()
            r2.<init>(r3, r4, r10)
            r1.add(r2)
            goto Lc2
        L40:
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r10.getEntities()
            if (r1 == 0) goto L9c
            int r3 = r1.length
            if (r3 != 0) goto L4a
            goto L9c
        L4a:
            bi.B r1 = p042bi.n.r0(r1)
            java.util.Iterator r1 = r1.iterator()
        L52:
            r3 = r0
        L53:
            r4 = r1
            bi.C r4 = (p042bi.C) r4
            java.util.Iterator<T> r5 = r4.f36212a
            boolean r5 = r5.hasNext()
            if (r5 == 0) goto L9d
            java.lang.Object r4 = r4.next()
            bi.A r4 = (p042bi.A) r4
            int r5 = r4.f36208a
            T r4 = r4.f36209b
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
            r6 = 2
            if (r5 <= r6) goto L6e
            goto L9d
        L6e:
            if (r5 != 0) goto L80
            r4.getTitle()
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r10.getEntities()
            if (r3 == 0) goto L52
            java.lang.Object r3 = p042bi.n.W(r2, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            goto L53
        L80:
            r4.getTitle()
            java.util.List r5 = getProfileImageAttributes$lambda$71(r9)
            ai.u r6 = new ai.u
            java.lang.String r7 = r4.getTitle()
            java.lang.String r8 = r4.getImageUrl()
            java.lang.String r4 = r4.getArtworkBGColor()
            r6.<init>(r7, r8, r4)
            r5.add(r6)
            goto L53
        L9c:
            r3 = r0
        L9d:
            if (r3 == 0) goto Lc2
            r3.getTitle()
            java.util.List r10 = getProfileImageAttributes$lambda$71(r9)
            java.util.List r1 = getProfileImageAttributes$lambda$71(r9)
            int r1 = r1.size()
            ai.u r2 = new ai.u
            java.lang.String r4 = r3.getTitle()
            java.lang.String r5 = r3.getImageUrl()
            java.lang.String r3 = r3.getArtworkBGColor()
            r2.<init>(r4, r5, r3)
            r10.add(r1, r2)
        Lc2:
            boolean r10 = r9.isInitialized()
            if (r10 == 0) goto Lcd
            java.util.List r9 = getProfileImageAttributes$lambda$71(r9)
            return r9
        Lcd:
            return r0
    }

    private static final java.util.List getProfileImageAttributes$lambda$70() {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            return r0
    }

    private static final java.util.List<p020ai.u<java.lang.String, java.lang.String, java.lang.String>> getProfileImageAttributes$lambda$71(p020ai.k<? extends java.util.List<p020ai.u<java.lang.String, java.lang.String, java.lang.String>>> r0) {
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    private final java.lang.String getSubtitle() {
            r10 = this;
            com.apple.android.music.mediaapi.models.Playlist r0 = r10.playlist
            r1 = 0
            if (r0 == 0) goto La
            java.util.Map r0 = r0.getViews()
            goto Lb
        La:
            r0 = r1
        Lb:
            r2 = 1
            if (r0 == 0) goto La9
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L16
            goto La9
        L16:
            com.apple.android.music.mediaapi.models.Playlist r0 = r10.playlist
            if (r0 == 0) goto L29
            java.util.Map r0 = r0.getViews()
            if (r0 == 0) goto L29
            java.lang.String r3 = "collaborators"
            java.lang.Object r0 = r0.get(r3)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            goto L2a
        L29:
            r0 = r1
        L2a:
            if (r0 == 0) goto La9
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r0.getEntities()
            r4 = 0
            if (r3 == 0) goto L45
            int r3 = r3.length
            if (r3 != r2) goto L45
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getEntities()
            if (r0 == 0) goto La9
            r0 = r0[r4]
            if (r0 == 0) goto La9
            java.lang.String r0 = r0.getTitle()
            goto Laa
        L45:
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r0.getEntities()
            if (r3 == 0) goto La9
            int r5 = r3.length
            r6 = r4
            r4 = r1
        L4e:
            if (r6 >= r5) goto La7
            r7 = r3[r6]
            r7.getTitle()
            com.apple.android.music.mediaapi.models.internals.Meta r8 = r7.getMeta()
            com.apple.android.music.mediaapi.models.internals.Meta r9 = r7.getMeta()
            if (r9 == 0) goto L62
            r9.getRole()
        L62:
            java.util.Objects.toString(r8)
            com.apple.android.music.mediaapi.models.internals.Meta r8 = r7.getMeta()
            if (r8 == 0) goto L70
            java.lang.String r8 = r8.getRole()
            goto L71
        L70:
            r8 = r1
        L71:
            java.lang.String r9 = "Host"
            boolean r8 = kotlin.jvm.internal.l.c(r8, r9)
            if (r8 == 0) goto La4
            java.lang.String r4 = r7.getTitle()
            e.i r7 = r10.context
            android.content.res.Resources r7 = r7.getResources()
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = r0.getEntities()
            kotlin.jvm.internal.l.d(r8)
            int r8 = r8.length
            int r8 = r8 - r2
            com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r0.getEntities()
            kotlin.jvm.internal.l.d(r9)
            int r9 = r9.length
            int r9 = r9 - r2
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r9}
            r9 = 2131886114(0x7f120022, float:1.9406798E38)
            java.lang.String r4 = r7.getQuantityString(r9, r8, r4)
        La4:
            int r6 = r6 + 1
            goto L4e
        La7:
            r0 = r4
            goto Laa
        La9:
            r0 = r1
        Laa:
            if (r0 == 0) goto Lb4
            int r3 = r0.length()
            if (r3 != 0) goto Lb3
            goto Lb4
        Lb3:
            return r0
        Lb4:
            com.apple.android.music.mediaapi.models.Playlist r0 = r10.playlist
            if (r0 == 0) goto Lc3
            boolean r0 = r0.isOwner()
            if (r0 != r2) goto Lc3
            java.lang.String r10 = com.apple.android.music.utils.C4153i.j()
            return r10
        Lc3:
            com.apple.android.music.mediaapi.models.Playlist r10 = r10.playlist
            if (r10 == 0) goto Ld2
            com.apple.android.music.mediaapi.models.internals.Attributes r10 = r10.getAttributes()
            if (r10 == 0) goto Ld2
            java.lang.String r10 = r10.getCuratorName()
            return r10
        Ld2:
            return r1
    }

    public static /* synthetic */ void h(android.view.View[] r0, android.animation.ValueAnimator r1) {
            animateUberHeader$lambda$199$lambda$178(r0, r1)
            return
    }

    private final void handlePlaylistActionButtonClick() {
            r6 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L7f
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.isReady()
            r1 = 1
            if (r0 != r1) goto L7f
            com.apple.android.music.mediaapi.models.Playlist r0 = r6.playlist
            if (r0 == 0) goto L7e
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r0.getLibraryAttributes()
            if (r2 == 0) goto L26
            int r2 = r2.getActionButtonState()
            r3 = 2
            if (r2 != r3) goto L26
            o7.A r6 = r6.callbacks
            r6.m()
            return
        L26:
            com.apple.android.music.download.controller.a r2 = com.apple.android.music.download.controller.a.f43025a
            r2.getClass()
            boolean r2 = com.apple.android.music.download.controller.a.o(r0)
            boolean r3 = r0.isFavoritePlaylist()
            if (r3 == 0) goto L57
            if (r2 == 0) goto L57
            e.i r3 = r6.context
            boolean r4 = r3 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r4 == 0) goto L40
            com.apple.android.music.common.activity.BaseActivity r3 = (com.apple.android.music.common.activity.BaseActivity) r3
            goto L41
        L40:
            r3 = 0
        L41:
            o7.A r4 = r6.callbacks
            com.apple.android.music.collection.mediaapi.viewmodel.g r4 = r4.j()
            int r4 = r4.getLaunchMode()
            r5 = 0
            if (r4 != r1) goto L4f
            goto L50
        L4f:
            r1 = r5
        L50:
            boolean r1 = com.apple.android.music.common.actionsheet.C3427s.g(r3, r0, r1, r5)
            if (r1 == 0) goto L57
            goto L7e
        L57:
            o7.E r1 = r6.playlistPageViewController
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            o7.A r4 = r6.callbacks
            com.apple.android.music.collection.mediaapi.viewmodel.g r4 = r4.j()
            int r4 = r4.getLaunchMode()
            java.lang.String r5 = "launch_mode"
            r3.putInt(r5, r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            r1.I0(r0, r3)
            if (r2 != 0) goto L79
            o7.A r1 = r6.callbacks
            r1.c(r0)
        L79:
            o7.A r6 = r6.callbacks
            r6.e(r0)
        L7e:
            return
        L7f:
            r6.postError()
            return
    }

    private final boolean hasCollabData() {
            r2 = this;
            com.apple.android.music.mediaapi.models.Playlist r2 = r2.playlist
            if (r2 == 0) goto L13
            java.util.Map r2 = r2.getViews()
            if (r2 == 0) goto L13
            java.lang.String r0 = "collaborators"
            java.lang.Object r2 = r2.get(r0)
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
            goto L14
        L13:
            r2 = 0
        L14:
            r0 = 0
            if (r2 == 0) goto L28
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r2.getEntities()
            if (r2 == 0) goto L28
            int r2 = r2.length
            r1 = 1
            if (r2 != 0) goto L23
            r2 = r1
            goto L24
        L23:
            r2 = r0
        L24:
            r2 = r2 ^ r1
            if (r2 != r1) goto L28
            return r1
        L28:
            return r0
    }

    public static /* synthetic */ void i(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.v1 r2, com.airbnb.epoxy.AbstractC3235l.a r3, int r4) {
            addExtraSection$lambda$137$lambda$136$lambda$135$lambda$134(r0, r1, r2, r3, r4)
            return
    }

    private final boolean isArtworkCached(com.apple.android.music.mediaapi.models.Playlist r1, java.lang.String r2, com.apple.android.music.model.ArtworkVariantType r3) {
            r0 = this;
            java.lang.Long r0 = r1.getPersistentId()
            if (r0 == 0) goto Lb
            long r0 = r0.longValue()
            goto Ld
        Lb:
            r0 = 0
        Ld:
            java.lang.String r0 = com.apple.android.music.common.N.q(r0, r2, r3)
            r1 = 0
            if (r0 == 0) goto L1e
            i7.j r2 = p179i7.j.INSTANCE     // Catch: java.io.IOException -> L1e
            java.lang.String r0 = r2.q(r0)     // Catch: java.io.IOException -> L1e
            if (r0 == 0) goto L1e
            r0 = 1
            return r0
        L1e:
            return r1
    }

    private final boolean isDarkArtwork() {
            r0 = this;
            m7.f r0 = r0.getColorScheme()
            boolean r0 = r0.d()
            return r0
    }

    private final java.lang.Boolean isDirectlyRelatedContentSection(java.lang.String r1) {
            r0 = this;
            o7.A r0 = r0.callbacks
            com.apple.android.music.collection.mediaapi.viewmodel.g r0 = r0.j()
            java.lang.Boolean r0 = r0.isDirectlyRelatedContent(r1)
            return r0
    }

    private final boolean isEmptyFavoritePlaylist(java.util.List<? extends com.airbnb.epoxy.AbstractC3245w<?>> r3) {
            r2 = this;
            com.apple.android.music.mediaapi.models.Playlist r0 = r2.playlist
            if (r0 == 0) goto L16
            boolean r0 = r0.isFavoritePlaylist()
            r1 = 1
            if (r0 != r1) goto L16
            boolean r2 = r2.isInSearchMode
            if (r2 != 0) goto L16
            boolean r2 = r3.isEmpty()
            if (r2 == 0) goto L16
            return r1
        L16:
            r2 = 0
            return r2
    }

    private final boolean isEmptyItem(java.util.List<? extends com.airbnb.epoxy.AbstractC3245w<?>> r1) {
            r0 = this;
            r0 = 0
            java.lang.Object r1 = p042bi.v.e0(r0, r1)
            com.airbnb.epoxy.w r1 = (com.airbnb.epoxy.AbstractC3245w) r1
            boolean r1 = r1 instanceof p337q7.i
            if (r1 == 0) goto Lc
            r0 = 1
        Lc:
            return r0
    }

    private final boolean isItemAvailable(com.apple.android.music.mediaapi.models.MediaEntity r4) {
            r3 = this;
            r4.isAvailable()
            com.apple.android.music.collection.mediaapi.controller.b r0 = r3.playlistPresenter
            java.lang.Boolean r0 = r0.f38573d
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r4.getLibraryAttributes()
            boolean r1 = r0 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            r2 = 0
            if (r1 == 0) goto L13
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r0 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r0
            goto L14
        L13:
            r0 = r2
        L14:
            if (r0 == 0) goto L19
            r0.getEndPointType()
        L19:
            com.apple.android.music.collection.mediaapi.controller.b r3 = r3.playlistPresenter
            java.lang.Boolean r3 = r3.f38573d
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r3 = kotlin.jvm.internal.l.c(r3, r0)
            if (r3 == 0) goto L4b
            boolean r3 = r4.isAvailable()
            if (r3 == 0) goto L49
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r4.getLibraryAttributes()
            boolean r4 = r3 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            if (r4 == 0) goto L36
            r2 = r3
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r2 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r2
        L36:
            if (r2 == 0) goto L47
            java.lang.Integer r3 = r2.getEndPointType()
            if (r3 != 0) goto L3f
            goto L47
        L3f:
            int r3 = r3.intValue()
            r4 = 2
            if (r3 != r4) goto L47
            goto L49
        L47:
            r3 = 1
            return r3
        L49:
            r3 = 0
            return r3
        L4b:
            boolean r3 = r4.isAvailable()
            return r3
    }

    private final boolean isPlaylistEditable() {
            r2 = this;
            com.apple.android.music.mediaapi.models.Playlist r0 = r2.playlist
            if (r0 == 0) goto L16
            boolean r0 = r0.canRemoveItems()
            r1 = 1
            if (r0 != r1) goto L16
            boolean r0 = r2.isInSearchMode
            if (r0 != 0) goto L16
            com.apple.android.music.collection.mediaapi.controller.b r2 = r2.playlistPresenter
            boolean r2 = r2.f38571b
            if (r2 != 0) goto L16
            return r1
        L16:
            r2 = 0
            return r2
    }

    public static /* synthetic */ void j(android.widget.ImageView r0, android.animation.ValueAnimator r1) {
            animateUberHeader$lambda$199$lambda$186$lambda$185(r0, r1)
            return
    }

    public static /* synthetic */ void k(android.graphics.drawable.GradientDrawable r0, m7.f.b r1, android.animation.ValueAnimator r2) {
            animateUberHeader$lambda$199$lambda$183$lambda$182(r0, r1, r2)
            return
    }

    public static /* synthetic */ void l(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.apple.android.music.q1 r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            addFooterModel$lambda$111$lambda$110(r0, r1, r2, r3)
            return
    }

    private final void loadUserPlaylistArtworkForTablet(com.apple.android.music.mediaapi.models.Playlist r5, java.lang.String r6) {
            r4 = this;
            boolean r0 = r5.isUserCreatedPlaylist()
            if (r0 == 0) goto L39
            java.lang.Long r0 = r5.getPersistentId()
            if (r0 != 0) goto Ld
            goto L18
        Ld:
            long r0 = r0.longValue()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L18
            goto L39
        L18:
            if (r6 == 0) goto L2c
            com.apple.android.music.model.ArtworkVariantType r0 = com.apple.android.music.model.ArtworkVariantType.DEFAULT     // Catch: java.lang.Exception -> L35
            boolean r0 = r4.isArtworkCached(r5, r6, r0)     // Catch: java.lang.Exception -> L35
            if (r0 == 0) goto L23
            goto L2c
        L23:
            r5.getTitle()     // Catch: java.lang.Exception -> L35
            com.apple.android.music.model.ArtworkVariantType r0 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT     // Catch: java.lang.Exception -> L35
            r4.populateNonUberArtwork(r5, r6, r0)     // Catch: java.lang.Exception -> L35
            return
        L2c:
            r5.getTitle()     // Catch: java.lang.Exception -> L35
            com.apple.android.music.model.ArtworkVariantType r0 = com.apple.android.music.model.ArtworkVariantType.DEFAULT     // Catch: java.lang.Exception -> L35
            r4.populateNonUberArtwork(r5, r6, r0)     // Catch: java.lang.Exception -> L35
            return
        L35:
            r5.getTitle()
            return
        L39:
            r5.isUserCreatedPlaylist()
            r5.getPersistentId()
            return
    }

    public static /* synthetic */ void m(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.apple.android.music.L r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            addHeaderModel$lambda$28$lambda$27(r0, r1, r2, r3)
            return
    }

    private final boolean mediaEntityHasCollabAttributes(com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r1 = this;
            com.apple.android.music.mediaapi.models.internals.Meta r1 = r2.getMeta()
            r2 = 0
            if (r1 == 0) goto L24
            java.util.Map r1 = r1.getAssociations()
            if (r1 == 0) goto L24
            java.lang.String r0 = "collaborators"
            java.lang.Object r1 = r1.get(r0)
            com.apple.android.music.mediaapi.models.internals.Association r1 = (com.apple.android.music.mediaapi.models.internals.Association) r1
            if (r1 == 0) goto L24
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r1.getEntities()
            if (r1 == 0) goto L24
            java.lang.Object r1 = p042bi.n.W(r2, r1)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            goto L25
        L24:
            r1 = 0
        L25:
            if (r1 == 0) goto L35
            java.lang.String r1 = r1.getId()
            if (r1 == 0) goto L35
            int r1 = r1.length()
            if (r1 <= 0) goto L35
            r1 = 1
            return r1
        L35:
            return r2
    }

    public static /* synthetic */ void n(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, android.view.View r1) {
            addHeaderModel$lambda$28$lambda$22$lambda$21$lambda$19(r0, r1)
            return
    }

    public static /* synthetic */ boolean o(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, int r2, android.view.View r3) {
            boolean r0 = addExtraSection$lambda$137$lambda$136$lambda$135$lambda$134$lambda$133$lambda$132(r0, r1, r2, r3)
            return r0
    }

    private static final void onDragOverScroll$lambda$149$lambda$148$lambda$147(p338q8.M3 r10, int r11) {
            r0 = 1
            r1 = 0
            r2 = 6
            androidx.constraintlayout.widget.ConstraintLayout r3 = r10.f70491g0
            java.lang.String r4 = "collectionPageHeader"
            kotlin.jvm.internal.l.f(r3, r4)
            android.view.ViewGroup$LayoutParams r4 = r3.getLayoutParams()
            if (r4 == 0) goto L75
            int r5 = r4.height
            androidx.constraintlayout.widget.ConstraintLayout r6 = r10.f70491g0
            if (r5 >= 0) goto L30
            r5 = 2131363972(0x7f0a0884, float:1.8347768E38)
            java.lang.Object r5 = r6.getTag(r5)
            boolean r7 = r5 instanceof java.lang.Integer
            if (r7 == 0) goto L24
            java.lang.Integer r5 = (java.lang.Integer) r5
            goto L25
        L24:
            r5 = 0
        L25:
            if (r5 == 0) goto L2c
            int r5 = r5.intValue()
            goto L2e
        L2c:
            int r5 = r4.height
        L2e:
            r4.height = r5
        L30:
            int r5 = r4.height
            int r7 = java.lang.Math.abs(r11)
            int r7 = r7 + r5
            r4.height = r7
            r3.setLayoutParams(r4)
            q8.t1 r3 = r10.f70499o0
            android.view.View r3 = r3.f30564d
            q8.n1 r4 = r10.f70498n0
            android.view.View r4 = r4.f30564d
            com.apple.android.music.common.views.EditorsTextParagraph r5 = r10.f70488d0
            com.apple.android.music.common.views.CustomTextView r7 = r10.f70490f0
            com.apple.android.music.common.views.CustomTextView r8 = r10.f70486b0
            com.google.android.flexbox.FlexboxLayout r10 = r10.f70484Z
            android.view.View[] r9 = new android.view.View[r2]
            r9[r1] = r7
            r9[r0] = r8
            r7 = 2
            r9[r7] = r10
            r10 = 3
            r9[r10] = r3
            r10 = 4
            r9[r10] = r4
            r10 = 5
            r9[r10] = r5
        L5e:
            if (r1 >= r2) goto L71
            r10 = r9[r1]
            float r3 = r10.getTranslationY()
            int r4 = java.lang.Math.abs(r11)
            float r4 = (float) r4
            float r3 = r3 + r4
            r10.setTranslationY(r3)
            int r1 = r1 + r0
            goto L5e
        L71:
            r6.requestLayout()
            return
        L75:
            java.lang.NullPointerException r10 = new java.lang.NullPointerException
            java.lang.String r11 = "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"
            r10.<init>(r11)
            throw r10
    }

    public static /* synthetic */ void onOptionSelectedToolbar$default(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.apple.android.music.mediaapi.models.Playlist r1, int r2, java.lang.Integer r3, int r4, java.lang.Object r5) {
            r4 = r4 & 4
            if (r4 == 0) goto L5
            r3 = 0
        L5:
            r0.onOptionSelectedToolbar(r1, r2, r3)
            return
    }

    private final void onSwipeItem(com.apple.android.music.mediaapi.models.MediaEntity r3, int r4) {
            r2 = this;
            if (r3 == 0) goto L5
            r3.getTitle()
        L5:
            if (r3 == 0) goto La
            r3.getId()
        La:
            if (r3 == 0) goto Lf
            r3.getPersistentId()
        Lf:
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L27
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.isReady()
            if (r0 == 0) goto L27
            if (r3 == 0) goto L2a
            o7.E r0 = r2.playlistPageViewController
            android.os.Bundle r1 = r2.arguments
            r0.K0(r3, r1)
            goto L2a
        L27:
            r2.postError()
        L2a:
            r2.putBackSwipedItem(r4)
            return
    }

    public static /* synthetic */ void p(android.view.View[] r0, android.animation.ValueAnimator r1) {
            animateNonUberHeader$lambda$168(r0, r1)
            return
    }

    private final void populateNonUberArtwork(com.apple.android.music.mediaapi.models.Playlist r8, java.lang.String r9, com.apple.android.music.model.ArtworkVariantType r10) {
            r7 = this;
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r8.getLibraryAttributes()
            boolean r1 = r0 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            r2 = 0
            if (r1 == 0) goto Lc
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r0 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r0
            goto Ld
        Lc:
            r0 = r2
        Ld:
            if (r0 == 0) goto L14
            com.apple.android.music.model.CoverArtworkRecipe r0 = r0.getCoverArtworkRecipe()
            goto L15
        L14:
            r0 = r2
        L15:
            if (r0 == 0) goto L1c
            java.lang.String r1 = r0.getVersion()
            goto L1d
        L1c:
            r1 = r2
        L1d:
            if (r0 == 0) goto L24
            com.apple.android.music.model.ColorInfo r0 = r0.getColorInfo()
            goto L25
        L24:
            r0 = r2
        L25:
            java.util.Map r3 = r8.getAllArtworkTokens()
            com.apple.android.music.model.ArtworkVariantType r4 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            java.lang.Object r3 = r3.get(r4)
            java.lang.String r3 = (java.lang.String) r3
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L40
            java.lang.String r6 = "rt."
            boolean r3 = Gj.w.E(r3, r6, r4)
            r3 = r3 ^ r5
            if (r3 != r5) goto L40
        L3e:
            r9 = r5
            goto L5f
        L40:
            if (r9 == 0) goto L49
            boolean r9 = r7.isArtworkCached(r8, r9, r10)
            if (r9 == 0) goto L49
            goto L3e
        L49:
            if (r1 != 0) goto L4c
            goto L3e
        L4c:
            if (r0 == 0) goto L4f
            goto L3e
        L4f:
            java.lang.String r9 = "0.0"
            boolean r9 = r1.equals(r9)
            if (r9 == 0) goto L59
        L57:
            r9 = r4
            goto L5f
        L59:
            java.lang.String r9 = "0.1"
            r1.equals(r9)
            goto L57
        L5f:
            Nj.r0 r0 = r7.recipeCoverBitmapCreationJob
            if (r0 == 0) goto L66
            r0.isActive()
        L66:
            java.util.Objects.toString(r0)
            if (r9 == 0) goto L89
            Nj.r0 r9 = r7.recipeCoverBitmapCreationJob
            if (r9 == 0) goto L76
            boolean r9 = r9.isActive()
            if (r9 != r5) goto L76
            goto L89
        L76:
            com.apple.android.music.model.CollectionItemView r8 = r8.toCollectionItemView(r2, r4)
            if (r8 != 0) goto L7d
            goto L89
        L7d:
            com.apple.android.music.model.extensions.DelegatingCollectionItemView r9 = new com.apple.android.music.model.extensions.DelegatingCollectionItemView
            androidx.lifecycle.MutableLiveData<java.lang.String[]> r7 = r7.headerLiveImageUrls
            r9.<init>(r8, r7, r5)
            com.apple.android.music.common.N r7 = com.apple.android.music.common.N.INSTANCE
            r7.x(r9, r10)
        L89:
            return
    }

    private final void postError() {
            r2 = this;
            boolean r0 = A.b.g()
            if (r0 == 0) goto L22
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.j()
            if (r0 == 0) goto L22
            o7.A r2 = r2.callbacks
            com.apple.android.music.collection.mediaapi.viewmodel.g r2 = r2.j()
            com.apple.android.music.collection.mediaapi.viewmodel.i r0 = new com.apple.android.music.collection.mediaapi.viewmodel.i
            com.apple.android.music.collection.mediaapi.viewmodel.h r1 = com.apple.android.music.collection.mediaapi.viewmodel.h.TRACKACTION_ML_NOT_READY
            r0.<init>(r1)
            r2.postError(r0)
            return
        L22:
            o7.A r2 = r2.callbacks
            com.apple.android.music.collection.mediaapi.viewmodel.g r2 = r2.j()
            com.apple.android.music.collection.mediaapi.viewmodel.i r0 = new com.apple.android.music.collection.mediaapi.viewmodel.i
            com.apple.android.music.collection.mediaapi.viewmodel.h r1 = com.apple.android.music.collection.mediaapi.viewmodel.h.TRACKACTION_SHOW_UPSELL
            r0.<init>(r1)
            r2.postError(r0)
            return
    }

    private final void putBackSwipedItem(int r2) {
            r1 = this;
            com.airbnb.epoxy.s r0 = r1.getAdapter()
            int r0 = r0.l
            boolean r0 = r1.isBuildingModels()
            if (r0 != 0) goto Lf
            r1.notifyModelChanged(r2)
        Lf:
            return
    }

    public static /* synthetic */ boolean q(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, int r2, android.view.View r3) {
            boolean r0 = addFooterModel$lambda$118$lambda$117$lambda$116$lambda$115$lambda$113(r0, r1, r2, r3)
            return r0
    }

    public static /* synthetic */ void r(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, int r2, com.apple.android.music.mediaapi.models.Playlist r3, p338q8.Qb r4, android.widget.CompoundButton r5, boolean r6) {
            addFooterModel$lambda$118$lambda$117$lambda$116$lambda$115$lambda$112(r0, r1, r2, r3, r4, r5, r6)
            return
    }

    public static /* synthetic */ java.util.List s() {
            java.util.List r0 = getProfileImageAttributes$lambda$70()
            return r0
    }

    private final void setPlaybackButtonsState(android.view.View r2, android.view.View r3, boolean r4) {
            r1 = this;
            r1 = 8
            r0 = 0
            if (r4 == 0) goto L12
            r2.setVisibility(r1)
            r2.setClickable(r0)
            r2.setFocusable(r0)
            r3.setVisibility(r0)
            return
        L12:
            r2.setVisibility(r0)
            r4 = 1
            r2.setClickable(r4)
            r2.setFocusable(r4)
            r3.setVisibility(r1)
            return
    }

    private final void setSearchWidgetIcon(android.widget.ImageView r1, boolean r2) {
            r0 = this;
            if (r2 == 0) goto L6
            r0 = 2131231962(0x7f0804da, float:1.808002E38)
            goto L9
        L6:
            r0 = 2131231961(0x7f0804d9, float:1.8080018E38)
        L9:
            r1.setImageResource(r0)
            return
    }

    private final boolean shouldAddNoResultsModel(java.util.List<? extends com.airbnb.epoxy.AbstractC3245w<?>> r3) {
            r2 = this;
            com.apple.android.music.mediaapi.models.Playlist r0 = r2.playlist
            if (r0 == 0) goto L16
            boolean r0 = r2.isInSearchMode
            if (r0 == 0) goto L16
            int r0 = r3.size()
            r1 = 1
            if (r0 != r1) goto L16
            boolean r2 = r2.isEmptyItem(r3)
            if (r2 == 0) goto L16
            return r1
        L16:
            r2 = 0
            return r2
    }

    private final boolean shouldShowTrackPosition() {
            r3 = this;
            com.apple.android.music.mediaapi.models.Playlist r0 = r3.playlist
            r1 = 0
            if (r0 == 0) goto L16
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto L16
            java.lang.Boolean r0 = r0.isChart()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            goto L17
        L16:
            r0 = r1
        L17:
            if (r0 != 0) goto L33
            com.apple.android.music.mediaapi.models.Playlist r3 = r3.playlist
            if (r3 == 0) goto L28
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r3.getAttributes()
            if (r3 == 0) goto L28
            java.lang.String r3 = r3.getPlaylistType()
            goto L29
        L28:
            r3 = 0
        L29:
            java.lang.String r0 = "replay"
            boolean r3 = kotlin.jvm.internal.l.c(r3, r0)
            if (r3 == 0) goto L32
            goto L33
        L32:
            return r1
        L33:
            r3 = 1
            return r3
    }

    private final void showEmptyFavoritePlaylistMessage() {
            r3 = this;
            com.apple.android.music.Z r0 = new com.apple.android.music.Z
            r0.<init>()
            java.lang.String r1 = "favorite_playlist_with_no_items"
            r0.p(r1)
            e.i r1 = r3.context
            r2 = 2132018328(0x7f140498, float:1.967496E38)
            java.lang.String r1 = r1.getString(r2)
            r0.t()
            r0.f38263x = r1
            e.i r1 = r3.context
            r2 = 2132018327(0x7f140497, float:1.9674958E38)
            java.lang.String r1 = r1.getString(r2)
            r0.t()
            r0.f38264y = r1
            A6.e r1 = new A6.e
            r2 = 4
            r1.<init>(r3, r2)
            r0.t()
            r0.f38262k = r1
            A6.f r1 = new A6.f
            r2 = 4
            r1.<init>(r2)
            r0.t()
            r0.l = r1
            r3.add(r0)
            return
    }

    private static final void showEmptyFavoritePlaylistMessage$lambda$97$lambda$94(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.apple.android.music.Z r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            androidx.databinding.ViewDataBinding r1 = r2.f37500a
            boolean r2 = r1 instanceof p338q8.X3
            if (r2 == 0) goto L9
            q8.X3 r1 = (p338q8.X3) r1
            goto La
        L9:
            r1 = 0
        La:
            if (r1 == 0) goto L18
            android.view.View r1 = r1.f30564d
            if (r1 == 0) goto L18
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$F r2 = new com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$F
            r2.<init>(r0, r1)
            p468x2.ViewTreeObserverOnPreDrawListenerC6775t.a(r1, r2)
        L18:
            return
    }

    private static final void showEmptyFavoritePlaylistMessage$lambda$97$lambda$96(com.apple.android.music.Z r1, com.airbnb.epoxy.AbstractC3235l.a r2) {
            androidx.databinding.ViewDataBinding r1 = r2.f37500a
            boolean r2 = r1 instanceof p338q8.X3
            if (r2 == 0) goto L9
            q8.X3 r1 = (p338q8.X3) r1
            goto La
        L9:
            r1 = 0
        La:
            if (r1 == 0) goto L25
            android.view.View r1 = r1.f30564d
            if (r1 == 0) goto L25
            android.view.ViewGroup$LayoutParams r2 = r1.getLayoutParams()
            if (r2 == 0) goto L1d
            r0 = -2
            r2.height = r0
            r1.setLayoutParams(r2)
            return
        L1d:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"
            r1.<init>(r2)
            throw r1
        L25:
            return
    }

    private final boolean showSeeAll(com.apple.android.music.mediaapi.models.internals.Relationship r1) {
            r0 = this;
            java.lang.String r0 = r1.getNext()
            r1 = 1
            if (r0 == 0) goto L10
            boolean r0 = Gj.A.Q(r0)
            if (r0 == 0) goto Le
            goto L10
        Le:
            r0 = 0
            goto L11
        L10:
            r0 = r1
        L11:
            r0 = r0 ^ r1
            return r0
    }

    private final void startCatalogHeaderMotionIfNeeded(android.view.TextureView r3, java.lang.String r4, java.lang.String r5) {
            r2 = this;
            android.view.TextureView$SurfaceTextureListener r0 = r3.getSurfaceTextureListener()
            boolean r1 = r0 instanceof Y7.d
            if (r1 == 0) goto Lb
            Y7.d r0 = (Y7.d) r0
            goto Lc
        Lb:
            r0 = 0
        Lc:
            r1 = 1
            if (r0 == 0) goto L16
            java.lang.String r0 = r0.f26792a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r4)
            r1 = r1 ^ r0
        L16:
            if (r4 == 0) goto L20
            if (r1 == 0) goto L20
            r2.createAndAssignMotionManager(r3, r4, r5)
            r2.restartMotion()
        L20:
            return
    }

    public static /* synthetic */ void t(android.view.View r0) {
            addTrackModel$lambda$91$lambda$90$lambda$88(r0)
            return
    }

    public static /* synthetic */ void u(android.graphics.drawable.GradientDrawable r0, android.animation.ValueAnimator r1) {
            animateUberHeader$lambda$199$lambda$181$lambda$180(r0, r1)
            return
    }

    public static /* synthetic */ void v(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.apple.android.music.Z r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            showEmptyFavoritePlaylistMessage$lambda$97$lambda$94(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ void w(com.apple.android.music.L r0, com.airbnb.epoxy.AbstractC3235l.a r1, float r2, float r3, int r4, int r5) {
            addHeaderModel$lambda$28$lambda$26(r0, r1, r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ void x(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, int r2, p337q7.e r3, q7.d.a r4, int r5) {
            addTrackModel$lambda$91$lambda$90(r0, r1, r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ void y(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.apple.android.music.mediaapi.models.Playlist r1, android.view.View r2) {
            addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$43(r0, r1, r2)
            return
    }

    public static /* synthetic */ void z(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, int r2, android.view.View r3) {
            addExtraSection$lambda$137$lambda$136$lambda$135$lambda$134$lambda$133$lambda$131(r0, r1, r2, r3)
            return
    }

    @Override // com.airbnb.epoxy.paging.PagedListEpoxyController
    public void addModels(java.util.List<? extends com.airbnb.epoxy.AbstractC3245w<?>> r4) {
            r3 = this;
            java.lang.String r0 = "models"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 0
            r3.buildPassCollabEnabled = r0
            r3.buildPassColorScheme = r0
            com.apple.android.music.mediaapi.models.Playlist r0 = r3.playlist
            if (r0 == 0) goto L14
            com.airbnb.epoxy.l r0 = r3.addHeaderModel(r0)
            r3.cachedHeader = r0
        L14:
            super.addModels(r4)
            boolean r0 = r3.isPlaylistEditable()
            r3.isUserPlaylistAndEditable = r0
            if (r0 == 0) goto L69
            com.apple.android.music.D0 r0 = new com.apple.android.music.D0
            r0.<init>()
            java.lang.String r1 = "add_music"
            r0.p(r1)
            boolean r1 = r3.isDarkArtwork()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.t()
            r0.f37944x = r1
            int r1 = r3.getArtworkBGColor()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.t()
            r0.f37945y = r1
            e.i r1 = r3.context
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2132019188(0x7f1407f4, float:1.9676704E38)
            java.lang.String r1 = r1.getString(r2)
            r0.t()
            r0.f37943k = r1
            A6.g r1 = new A6.g
            r2 = 8
            r1.<init>(r3, r2)
            r0.t()
            com.airbnb.epoxy.q0 r2 = new com.airbnb.epoxy.q0
            r2.<init>(r1)
            r0.l = r2
            r3.add(r0)
        L69:
            com.apple.android.music.mediaapi.models.Playlist r0 = r3.playlist
            if (r0 == 0) goto L81
            boolean r1 = r3.isInSearchMode
            if (r1 != 0) goto L81
            com.apple.android.music.collection.mediaapi.controller.b r1 = r3.playlistPresenter
            boolean r0 = r1.o(r0)
            r0 = r0 ^ 1
            com.apple.android.music.mediaapi.models.Playlist r1 = r3.playlist
            kotlin.jvm.internal.l.d(r1)
            r3.addFooterModel(r4, r1, r0)
        L81:
            boolean r0 = r3.shouldAddNoResultsModel(r4)
            r3.hasNoSearchResults = r0
            if (r0 == 0) goto L8d
            r3.addNoSearchResultsModel()
            goto L96
        L8d:
            boolean r4 = r3.isEmptyFavoritePlaylist(r4)
            if (r4 == 0) goto L96
            r3.showEmptyFavoritePlaylistMessage()
        L96:
            com.apple.android.music.mediaapi.models.Playlist r4 = r3.playlist
            if (r4 == 0) goto La5
            boolean r4 = r3.isInSearchMode
            if (r4 == 0) goto La5
            boolean r4 = r3.isLoadingMoreSearchResults
            if (r4 == 0) goto La5
            r3.addBottomLoadingModel()
        La5:
            return
    }

    public final android.animation.Animator animateHeader(boolean r8, long r9, androidx.databinding.ViewDataBinding r11) {
            r7 = this;
            kotlin.Pair<java.lang.Long, java.lang.Boolean> r0 = r7.mPendingRestorePropertiesHeader
            r1 = 0
            if (r0 == 0) goto L7
            r0 = 1
            goto L8
        L7:
            r0 = r1
        L8:
            boolean r2 = r7.isHeaderExpandRequested
            r3 = 0
            if (r8 != r2) goto L11
            if (r0 == 0) goto L10
            goto L11
        L10:
            return r3
        L11:
            r7.isHeaderExpandRequested = r8
            if (r8 != 0) goto L17
            r7.isHeaderExpanded = r8
        L17:
            kotlin.jvm.internal.F r2 = new kotlin.jvm.internal.F
            r2.<init>()
            r7.mPendingRestorePropertiesHeader = r3
            com.airbnb.epoxy.s r4 = r7.getAdapter()
            int r4 = r4.l
            if (r4 <= 0) goto L2f
            com.airbnb.epoxy.s r4 = r7.getAdapter()
            com.airbnb.epoxy.w r4 = r4.H()
            goto L30
        L2f:
            r4 = r3
        L30:
            boolean r5 = r4 instanceof com.apple.android.music.K
            if (r5 == 0) goto L8a
            o7.A r5 = r7.callbacks
            android.view.View r5 = r5.h()
            r2.f62969a = r5
            if (r11 == 0) goto L3f
            goto L66
        L3f:
            com.airbnb.epoxy.s r11 = r7.getAdapter()
            com.airbnb.epoxy.h r11 = r11.f37487f
            F.u<com.airbnb.epoxy.J> r11 = r11.f37491a
            long r5 = r4.f37592a
            java.lang.Object r11 = r11.b(r5)
            com.airbnb.epoxy.J r11 = (com.airbnb.epoxy.J) r11
            if (r11 == 0) goto L57
            r11.s()
            com.airbnb.epoxy.u r11 = r11.w
            goto L58
        L57:
            r11 = r3
        L58:
            boolean r5 = r11 instanceof com.airbnb.epoxy.AbstractC3235l.a
            if (r5 == 0) goto L5f
            com.airbnb.epoxy.l$a r11 = (com.airbnb.epoxy.AbstractC3235l.a) r11
            goto L60
        L5f:
            r11 = r3
        L60:
            if (r11 == 0) goto L65
            androidx.databinding.ViewDataBinding r11 = r11.f37500a
            goto L66
        L65:
            r11 = r3
        L66:
            boolean r5 = r11 instanceof p338q8.J3
            if (r5 == 0) goto L6d
            q8.J3 r11 = (p338q8.J3) r11
            goto L6e
        L6d:
            r11 = r3
        L6e:
            if (r11 == 0) goto L76
            android.animation.Animator r3 = r7.animateNonUberHeader(r8, r11, r9)
            goto Le6
        L76:
            kotlin.Pair r9 = new kotlin.Pair
            com.apple.android.music.K r4 = (com.apple.android.music.K) r4
            long r10 = r4.f37592a
            java.lang.Long r10 = java.lang.Long.valueOf(r10)
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r8)
            r9.<init>(r10, r11)
            r7.mPendingRestorePropertiesHeader = r9
            goto Le6
        L8a:
            boolean r5 = r4 instanceof com.apple.android.music.L
            if (r5 == 0) goto Le3
            o7.A r5 = r7.callbacks
            android.view.View r5 = r5.i()
            r2.f62969a = r5
            if (r11 == 0) goto L99
            goto Lc0
        L99:
            com.airbnb.epoxy.s r11 = r7.getAdapter()
            com.airbnb.epoxy.h r11 = r11.f37487f
            F.u<com.airbnb.epoxy.J> r11 = r11.f37491a
            long r5 = r4.f37592a
            java.lang.Object r11 = r11.b(r5)
            com.airbnb.epoxy.J r11 = (com.airbnb.epoxy.J) r11
            if (r11 == 0) goto Lb1
            r11.s()
            com.airbnb.epoxy.u r11 = r11.w
            goto Lb2
        Lb1:
            r11 = r3
        Lb2:
            boolean r5 = r11 instanceof com.airbnb.epoxy.AbstractC3235l.a
            if (r5 == 0) goto Lb9
            com.airbnb.epoxy.l$a r11 = (com.airbnb.epoxy.AbstractC3235l.a) r11
            goto Lba
        Lb9:
            r11 = r3
        Lba:
            if (r11 == 0) goto Lbf
            androidx.databinding.ViewDataBinding r11 = r11.f37500a
            goto Lc0
        Lbf:
            r11 = r3
        Lc0:
            boolean r5 = r11 instanceof p338q8.M3
            if (r5 == 0) goto Lc7
            q8.M3 r11 = (p338q8.M3) r11
            goto Lc8
        Lc7:
            r11 = r3
        Lc8:
            if (r11 == 0) goto Lcf
            android.animation.Animator r3 = r7.animateUberHeader(r8, r11, r9)
            goto Le6
        Lcf:
            kotlin.Pair r9 = new kotlin.Pair
            com.apple.android.music.L r4 = (com.apple.android.music.L) r4
            long r10 = r4.f37592a
            java.lang.Long r10 = java.lang.Long.valueOf(r10)
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r8)
            r9.<init>(r10, r11)
            r7.mPendingRestorePropertiesHeader = r9
            goto Le6
        Le3:
            java.util.Objects.toString(r4)
        Le6:
            if (r3 == 0) goto L102
            boolean r9 = r3.isStarted()
            if (r9 == 0) goto Lfa
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$q r9 = new com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$q
            r9.<init>(r7, r8)
            r3.addListener(r9)
            b0(r2, r0, r7, r8)
            return r3
        Lfa:
            r7.isHeaderExpanded = r8
            r7.isHeaderAnimating = r1
            b0(r2, r0, r7, r8)
            return r3
        L102:
            r7.isHeaderExpanded = r8
            r7.isHeaderAnimating = r1
            b0(r2, r0, r7, r8)
            return r3
    }

    /* JADX INFO: renamed from: buildItemModel, reason: avoid collision after fix types in other method */
    public com.airbnb.epoxy.AbstractC3245w<?> buildItemModel2(int r5, com.apple.android.music.mediaapi.models.MediaEntity r6) {
            r4 = this;
            r0 = 0
            r1 = 1
            if (r6 == 0) goto L30
            java.lang.String r2 = r6.getId()
            java.lang.String r3 = "empty_entity_id"
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 == 0) goto L11
            goto L30
        L11:
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r6.getAttributes()
            if (r2 != 0) goto L2b
            r6.getId()
            q7.i r4 = new q7.i
            r4.<init>()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Number[] r6 = new java.lang.Number[r1]
            r6[r0] = r5
            r4.r(r6)
            return r4
        L2b:
            com.airbnb.epoxy.w r4 = r4.addTrackModel(r6, r5)
            return r4
        L30:
            q7.i r4 = new q7.i
            r4.<init>()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Number[] r6 = new java.lang.Number[r1]
            r6[r0] = r5
            r4.r(r6)
            return r4
    }

    @Override // com.airbnb.epoxy.paging.PagedListEpoxyController
    public /* bridge */ /* synthetic */ com.airbnb.epoxy.AbstractC3245w buildItemModel(int r1, com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            com.airbnb.epoxy.w r0 = r0.buildItemModel2(r1, r2)
            return r0
    }

    public final void clearCachedHeader() {
            r1 = this;
            r0 = 0
            r1.cachedHeader = r0
            return
    }

    public final android.graphics.Bitmap getBitmapFromLayoutWithComposeView(android.view.ViewGroup r10, int r11, int r12, android.graphics.Bitmap r13) {
            r9 = this;
            java.lang.String r9 = "view"
            kotlin.jvm.internal.l.g(r10, r9)
            android.graphics.Bitmap$Config r9 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r9 = android.graphics.Bitmap.createBitmap(r11, r12, r9)
            java.lang.String r0 = "createBitmap(...)"
            kotlin.jvm.internal.l.f(r9, r0)
            android.graphics.Canvas r0 = new android.graphics.Canvas
            r0.<init>(r9)
            r1 = -1
            r0.drawColor(r1)
            int r1 = r10.getChildCount()
            r2 = 0
            r3 = r2
        L1f:
            if (r3 >= r1) goto L6b
            android.view.View r4 = r10.getChildAt(r3)
            boolean r5 = r4 instanceof androidx.compose.ui.platform.ComposeView
            r6 = 0
            if (r5 == 0) goto L55
            if (r13 == 0) goto L33
            android.graphics.Bitmap$Config r4 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r4 = r13.copy(r4, r2)
            goto L34
        L33:
            r4 = r6
        L34:
            if (r4 == 0) goto L68
            int r5 = r0.getWidth()
            int r7 = r4.getWidth()
            int r5 = r5 - r7
            int r5 = r5 / 2
            int r7 = r0.getHeight()
            int r8 = r4.getHeight()
            int r7 = r7 - r8
            int r7 = r7 / 2
            float r5 = (float) r5
            float r7 = (float) r7
            r0.drawBitmap(r4, r5, r7, r6)
            r4.recycle()
            goto L68
        L55:
            com.apple.android.music.utils.i1 r5 = com.apple.android.music.utils.i1.f51301b
            kotlin.jvm.internal.l.d(r4)
            r5.getClass()
            android.graphics.Bitmap r4 = com.apple.android.music.utils.i1.v(r4, r11, r12)
            r5 = 0
            r0.drawBitmap(r4, r5, r5, r6)
            r4.recycle()
        L68:
            int r3 = r3 + 1
            goto L1f
        L6b:
            return r9
    }

    public final boolean getHasNoSearchResults() {
            r0 = this;
            boolean r0 = r0.hasNoSearchResults
            return r0
    }

    public final com.apple.android.music.mediaapi.repository.MediaApiResponse getPageData() {
            r0 = this;
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = r0.pageData
            return r0
    }

    public final com.apple.android.music.mediaapi.models.Playlist getPlaylist() {
            r0 = this;
            com.apple.android.music.mediaapi.models.Playlist r0 = r0.playlist
            return r0
    }

    public final com.apple.android.music.collection.mediaapi.controller.b getPlaylistPresenter() {
            r0 = this;
            com.apple.android.music.collection.mediaapi.controller.b r0 = r0.playlistPresenter
            return r0
    }

    public final int getSoftKeyboardVisibleHeight() {
            r0 = this;
            int r0 = r0.softKeyboardVisibleHeight
            return r0
    }

    public final java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> getSuggestedItems$app_fuseRelease() {
            r0 = this;
            java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r0 = r0.suggestedItems
            return r0
    }

    @Override // p054c8.j
    public boolean isBuildingModelsInProgress() {
            r0 = this;
            boolean r0 = super.isBuildingModels()
            return r0
    }

    public final boolean isHeaderAnimating() {
            r0 = this;
            boolean r0 = r0.isHeaderAnimating
            return r0
    }

    public final boolean isHeaderBound() {
            r3 = this;
            com.airbnb.epoxy.s r0 = r3.getAdapter()
            int r0 = r0.l
            if (r0 <= 0) goto L42
            com.airbnb.epoxy.s r0 = r3.getAdapter()
            com.airbnb.epoxy.w r0 = r0.H()
            boolean r1 = r0 instanceof com.apple.android.music.K
            r2 = 0
            if (r1 == 0) goto L18
            com.apple.android.music.K r0 = (com.apple.android.music.K) r0
            goto L19
        L18:
            r0 = r2
        L19:
            if (r0 == 0) goto L1c
            goto L2c
        L1c:
            com.airbnb.epoxy.s r0 = r3.getAdapter()
            com.airbnb.epoxy.w r0 = r0.H()
            boolean r1 = r0 instanceof com.apple.android.music.L
            if (r1 == 0) goto L2b
            r2 = r0
            com.apple.android.music.L r2 = (com.apple.android.music.L) r2
        L2b:
            r0 = r2
        L2c:
            if (r0 == 0) goto L42
            com.airbnb.epoxy.s r3 = r3.getAdapter()
            com.airbnb.epoxy.h r3 = r3.f37487f
            F.u<com.airbnb.epoxy.J> r3 = r3.f37491a
            long r0 = r0.f37592a
            java.lang.Object r3 = r3.b(r0)
            com.airbnb.epoxy.J r3 = (com.airbnb.epoxy.J) r3
            if (r3 == 0) goto L42
            r3 = 1
            return r3
        L42:
            r3 = 0
            return r3
    }

    public final boolean isHeaderExpanded() {
            r0 = this;
            boolean r0 = r0.isHeaderExpanded
            return r0
    }

    public final boolean isInSearchMode() {
            r0 = this;
            boolean r0 = r0.isInSearchMode
            return r0
    }

    public final boolean isLoadingMoreSearchResults() {
            r0 = this;
            boolean r0 = r0.isLoadingMoreSearchResults
            return r0
    }

    @Override // Ha.a
    public void onAddToLibraryItemActionSwiped(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2) {
            r0 = this;
            if (r1 == 0) goto L5
            r1.getTitle()
        L5:
            if (r1 == 0) goto La
            r1.getId()
        La:
            if (r1 == 0) goto Lf
            r1.getPersistentId()
        Lf:
            r0.onSwipeItem(r1, r2)
            return
    }

    @Override // Ha.a
    public void onAddToQueueItemActionSwiped(com.apple.android.music.mediaapi.models.MediaEntity r2, int r3) {
            r1 = this;
            if (r2 == 0) goto L5
            r2.getTitle()
        L5:
            if (r2 == 0) goto La
            r2.getId()
        La:
            if (r2 == 0) goto Lf
            r2.getPersistentId()
        Lf:
            if (r2 == 0) goto L17
            o7.E r0 = r1.playlistPageViewController
            r0.X(r2)
            goto L1a
        L17:
            r1.postError()
        L1a:
            r1.putBackSwipedItem(r3)
            return
    }

    @Override // com.airbnb.epoxy.r
    public void onAttachedToRecyclerView(androidx.recyclerview.widget.RecyclerView r2) {
            r1 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r2, r0)
            com.airbnb.epoxy.M r1 = r1.mVisibilityTracker
            r1.a(r2)
            androidx.recyclerview.widget.RecyclerView$n r1 = r2.getLayoutManager()
            boolean r2 = r1 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r2 == 0) goto L15
            androidx.recyclerview.widget.LinearLayoutManager r1 = (androidx.recyclerview.widget.LinearLayoutManager) r1
            goto L16
        L15:
            r1 = 0
        L16:
            if (r1 == 0) goto L1b
            r2 = 1
            r1.f33095b0 = r2
        L1b:
            return
    }

    @Override // Ha.a
    public void onDeleteFromLibraryItemActionSwiped(com.apple.android.music.mediaapi.models.MediaEntity r17, int r18) {
            r16 = this;
            r0 = r16
            r7 = r18
            r8 = 1
            int r6 = r7 + (-1)
            if (r17 == 0) goto Lc
            r17.getTitle()
        Lc:
            if (r17 == 0) goto L11
            r17.getId()
        L11:
            if (r17 == 0) goto L16
            r17.getPersistentId()
        L16:
            com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()
            if (r1 == 0) goto L16e
            com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
            boolean r1 = r1.isReady()
            if (r1 == 0) goto L16e
            if (r17 == 0) goto L171
            com.apple.android.music.mediaapi.models.Playlist r1 = r0.playlist
            r2 = 0
            r9 = 0
            if (r1 == 0) goto L127
            boolean r1 = r1.canRemoveItems()
            if (r1 != r8) goto L127
            if (r6 < 0) goto L127
            com.apple.android.music.mediaapi.models.Playlist r1 = r0.playlist
            if (r1 == 0) goto L3d
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            goto L3e
        L3d:
            r1 = r9
        L3e:
            java.lang.String r3 = "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes"
            kotlin.jvm.internal.l.e(r1, r3)
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r1
            r1.getCanRemoveItems()
            com.apple.android.music.mediaapi.models.Playlist r1 = r0.playlist
            if (r1 == 0) goto L117
            java.lang.Long r1 = r1.getPersistentId()
            if (r1 == 0) goto L117
            long r3 = r1.longValue()
            o7.E r1 = r0.playlistPageViewController
            com.apple.android.music.mediaapi.models.Playlist r5 = r0.playlist
            if (r5 == 0) goto L61
            java.lang.String r5 = r5.getId()
            goto L62
        L61:
            r5 = r9
        L62:
            kotlin.jvm.internal.l.d(r5)
            r1.getClass()
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r10 = r17.getLibraryAttributes()
            if (r10 == 0) goto L79
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r10 = r17.getLibraryAttributes()
            boolean r10 = r10.isDownloaded()
            if (r10 == 0) goto L79
            r2 = r8
        L79:
            com.apple.android.music.common.activity.BaseActivity r10 = r1.K()
            if (r10 == 0) goto L171
            if (r2 == 0) goto Lcd
            com.apple.android.music.settings.services.MediaTransferService$b r10 = com.apple.android.music.settings.services.MediaTransferService.f49220f
            com.apple.android.music.settings.services.MediaTransferService$b r11 = com.apple.android.music.settings.services.MediaTransferService.b.ONGOING
            if (r10 != r11) goto Lcd
            com.apple.android.music.common.activity.BaseActivity r2 = r1.K()
            com.apple.android.music.commerce.fragments.b$c r3 = new com.apple.android.music.commerce.fragments.b$c
            r3.<init>()
            com.apple.android.music.common.activity.BaseActivity r4 = r1.K()
            android.content.res.Resources r4 = r4.getResources()
            r5 = 2132018946(0x7f140702, float:1.9676213E38)
            java.lang.String r4 = r4.getString(r5)
            r3.f40223a = r4
            com.apple.android.music.download.g r4 = com.apple.android.music.settings.services.MediaTransferService.f49219e
            com.apple.android.music.download.g r5 = com.apple.android.music.download.g.SDCARD
            if (r4 != r5) goto Lb7
            com.apple.android.music.common.activity.BaseActivity r1 = r1.K()
            android.content.res.Resources r1 = r1.getResources()
            r4 = 2132018944(0x7f140700, float:1.9676209E38)
            java.lang.String r1 = r1.getString(r4)
            goto Lc6
        Lb7:
            com.apple.android.music.common.activity.BaseActivity r1 = r1.K()
            android.content.res.Resources r1 = r1.getResources()
            r4 = 2132018942(0x7f1406fe, float:1.9676205E38)
            java.lang.String r1 = r1.getString(r4)
        Lc6:
            r3.f40224b = r1
            r2.l0(r3)
            goto L171
        Lcd:
            if (r2 == 0) goto L171
            com.apple.android.music.common.activity.BaseActivity r10 = r1.K()
            java.util.ArrayList r11 = new java.util.ArrayList
            r1 = 2
            r11.<init>(r1)
            com.apple.android.music.commerce.fragments.b$e r12 = com.apple.android.music.commerce.fragments.C3368b.e.VERTICAL
            r1 = 2132018205(0x7f14041d, float:1.967471E38)
            java.lang.String r13 = r10.getString(r1)
            com.apple.android.music.commerce.fragments.b$d r14 = new com.apple.android.music.commerce.fragments.b$d
            r1 = 2132019324(0x7f14087c, float:1.967698E38)
            java.lang.String r15 = r10.getString(r1)
            com.apple.android.music.common.actionsheet.d r1 = new com.apple.android.music.common.actionsheet.d
            r2 = r5
            r5 = r17
            r1.<init>(r2, r3, r5, r6)
            r14.<init>(r15, r1)
            r11.add(r14)
            com.apple.android.music.commerce.fragments.b$d r1 = new com.apple.android.music.commerce.fragments.b$d
            r2 = 2132017813(0x7f140295, float:1.9673915E38)
            java.lang.String r2 = r10.getString(r2)
            r1.<init>(r2, r9)
            com.apple.android.music.commerce.fragments.b$c r1 = I6.P.d(r11, r1)
            r1.f40224b = r13
            r1.f40225c = r11
            r1.f40226d = r8
            if (r12 == 0) goto L113
            r1.f40228f = r12
        L113:
            r10.l0(r1)
            goto L171
        L117:
            r5 = r17
            o7.E r1 = r0.playlistPageViewController
            com.apple.android.music.mediaapi.models.Playlist r3 = r0.playlist
            if (r3 == 0) goto L123
            java.lang.String r9 = r3.getId()
        L123:
            r1.Y(r5, r9, r2)
            goto L171
        L127:
            r5 = r17
            com.apple.android.music.mediaapi.models.Playlist r1 = r0.playlist
            if (r1 == 0) goto L141
            boolean r1 = r1.isFavoritePlaylist()
            if (r1 != r8) goto L141
            o7.E r1 = r0.playlistPageViewController
            com.apple.android.music.mediaapi.models.Playlist r2 = r0.playlist
            if (r2 == 0) goto L13d
            java.lang.String r9 = r2.getId()
        L13d:
            r1.Y(r5, r9, r8)
            goto L171
        L141:
            e.i r1 = r0.context
            boolean r3 = r1 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r3 == 0) goto L14a
            com.apple.android.music.common.activity.BaseActivity r1 = (com.apple.android.music.common.activity.BaseActivity) r1
            goto L14b
        L14a:
            r1 = r9
        L14b:
            o7.A r3 = r0.callbacks
            com.apple.android.music.collection.mediaapi.viewmodel.g r3 = r3.j()
            int r3 = r3.getLaunchMode()
            if (r3 != r8) goto L159
            r3 = r8
            goto L15a
        L159:
            r3 = r2
        L15a:
            boolean r1 = com.apple.android.music.common.actionsheet.C3427s.g(r1, r5, r3, r8)
            if (r1 != 0) goto L171
            o7.E r1 = r0.playlistPageViewController
            com.apple.android.music.mediaapi.models.Playlist r3 = r0.playlist
            if (r3 == 0) goto L16a
            java.lang.String r9 = r3.getId()
        L16a:
            r1.Y(r5, r9, r2)
            goto L171
        L16e:
            r0.postError()
        L171:
            r0.putBackSwipedItem(r7)
            return
    }

    @Override // com.airbnb.epoxy.r
    public void onDetachedFromRecyclerView(androidx.recyclerview.widget.RecyclerView r2) {
            r1 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r2, r0)
            com.airbnb.epoxy.M r1 = r1.mVisibilityTracker
            r1.c(r2)
            return
    }

    @Override // Ha.a
    public void onDownloadItemActionSwiped(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2) {
            r0 = this;
            if (r1 == 0) goto L5
            r1.getTitle()
        L5:
            if (r1 == 0) goto La
            r1.getId()
        La:
            if (r1 == 0) goto Lf
            r1.getPersistentId()
        Lf:
            r0.onSwipeItem(r1, r2)
            return
    }

    public final void onDragOverScroll(int r4) {
            r3 = this;
            if (r4 >= 0) goto L5b
            boolean r0 = r3.isHeaderExpanded
            if (r0 == 0) goto L5b
            com.airbnb.epoxy.s r0 = r3.getAdapter()
            int r0 = r0.l
            if (r0 <= 0) goto L5b
            com.airbnb.epoxy.s r0 = r3.getAdapter()
            com.airbnb.epoxy.w r0 = r0.H()
            boolean r1 = r0 instanceof com.apple.android.music.L
            r2 = 0
            if (r1 == 0) goto L1e
            com.apple.android.music.L r0 = (com.apple.android.music.L) r0
            goto L1f
        L1e:
            r0 = r2
        L1f:
            if (r0 == 0) goto L5b
            com.airbnb.epoxy.s r3 = r3.getAdapter()
            com.airbnb.epoxy.h r3 = r3.f37487f
            F.u<com.airbnb.epoxy.J> r3 = r3.f37491a
            long r0 = r0.f37592a
            java.lang.Object r3 = r3.b(r0)
            com.airbnb.epoxy.J r3 = (com.airbnb.epoxy.J) r3
            if (r3 == 0) goto L39
            r3.s()
            com.airbnb.epoxy.u r3 = r3.w
            goto L3a
        L39:
            r3 = r2
        L3a:
            boolean r0 = r3 instanceof com.airbnb.epoxy.AbstractC3235l.a
            if (r0 == 0) goto L41
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            goto L42
        L41:
            r3 = r2
        L42:
            if (r3 == 0) goto L47
            androidx.databinding.ViewDataBinding r3 = r3.f37500a
            goto L48
        L47:
            r3 = r2
        L48:
            boolean r0 = r3 instanceof p338q8.M3
            if (r0 == 0) goto L4f
            r2 = r3
            q8.M3 r2 = (p338q8.M3) r2
        L4f:
            if (r2 == 0) goto L5b
            o7.O r3 = new o7.O
            r3.<init>(r2, r4)
            androidx.constraintlayout.widget.ConstraintLayout r4 = r2.f70491g0
            r4.post(r3)
        L5b:
            return
    }

    public final void onDragOverScrollEnded() {
            r13 = this;
            r0 = 6
            r1 = 0
            r2 = 1
            com.airbnb.epoxy.s r3 = r13.getAdapter()
            int r3 = r3.l
            if (r3 <= 0) goto Lf8
            com.airbnb.epoxy.s r3 = r13.getAdapter()
            com.airbnb.epoxy.w r3 = r3.H()
            boolean r4 = r3 instanceof com.apple.android.music.L
            r5 = 0
            if (r4 == 0) goto L1b
            com.apple.android.music.L r3 = (com.apple.android.music.L) r3
            goto L1c
        L1b:
            r3 = r5
        L1c:
            if (r3 == 0) goto Lf8
            com.airbnb.epoxy.s r13 = r13.getAdapter()
            com.airbnb.epoxy.h r13 = r13.f37487f
            F.u<com.airbnb.epoxy.J> r13 = r13.f37491a
            long r3 = r3.f37592a
            java.lang.Object r13 = r13.b(r3)
            com.airbnb.epoxy.J r13 = (com.airbnb.epoxy.J) r13
            if (r13 == 0) goto L36
            r13.s()
            com.airbnb.epoxy.u r13 = r13.w
            goto L37
        L36:
            r13 = r5
        L37:
            boolean r3 = r13 instanceof com.airbnb.epoxy.AbstractC3235l.a
            if (r3 == 0) goto L3e
            com.airbnb.epoxy.l$a r13 = (com.airbnb.epoxy.AbstractC3235l.a) r13
            goto L3f
        L3e:
            r13 = r5
        L3f:
            if (r13 == 0) goto L44
            androidx.databinding.ViewDataBinding r13 = r13.f37500a
            goto L45
        L44:
            r13 = r5
        L45:
            boolean r3 = r13 instanceof p338q8.M3
            if (r3 == 0) goto L4c
            q8.M3 r13 = (p338q8.M3) r13
            goto L4d
        L4c:
            r13 = r5
        L4d:
            if (r13 == 0) goto Lf8
            androidx.constraintlayout.widget.ConstraintLayout r3 = r13.f70491g0
            r4 = 2131363972(0x7f0a0884, float:1.8347768E38)
            java.lang.Object r4 = r3.getTag(r4)
            boolean r6 = r4 instanceof java.lang.Integer
            if (r6 == 0) goto L5f
            r5 = r4
            java.lang.Integer r5 = (java.lang.Integer) r5
        L5f:
            if (r5 == 0) goto Lf8
            int r4 = r5.intValue()
            int r5 = r3.getHeight()
            if (r5 <= r4) goto Lf8
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$c r5 = com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.HEIGHT_PROPERTY
            int r6 = r3.getHeight()
            int[] r4 = new int[]{r6, r4}
            android.animation.ObjectAnimator r3 = android.animation.ObjectAnimator.ofInt(r3, r5, r4)
            android.animation.Animator[] r4 = new android.animation.Animator[r2]
            r4[r1] = r3
            java.util.ArrayList r3 = p042bi.o.v(r4)
            q8.n1 r4 = r13.f70498n0
            android.view.View r4 = r4.f30564d
            q8.t1 r5 = r13.f70499o0
            android.view.View r5 = r5.f30564d
            com.google.android.flexbox.FlexboxLayout r6 = r13.f70484Z
            com.apple.android.music.common.views.EditorsTextParagraph r7 = r13.f70488d0
            com.apple.android.music.common.views.CustomTextView r8 = r13.f70490f0
            com.apple.android.music.common.views.CustomTextView r13 = r13.f70486b0
            android.view.View[] r9 = new android.view.View[r0]
            r9[r1] = r8
            r9[r2] = r13
            r13 = 2
            r9[r13] = r6
            r13 = 3
            r9[r13] = r4
            r13 = 4
            r9[r13] = r7
            r13 = 5
            r9[r13] = r5
            r13 = r1
            r4 = r13
        La5:
            if (r13 >= r0) goto Lde
            r5 = r9[r13]
            android.util.Property r6 = android.view.View.TRANSLATION_Y
            float[] r7 = new float[r2]
            r8 = 0
            r7[r1] = r8
            android.animation.ObjectAnimator r6 = android.animation.ObjectAnimator.ofFloat(r5, r6, r7)
            kotlin.jvm.internal.l.d(r5)
            int r5 = r5.getVisibility()
            if (r5 != 0) goto Ld0
            int r5 = com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.STAGGERED_OVERSCROLL_END_ANIM_START_DELAY
            int r5 = r5 * r4
            float r5 = (float) r5
            float r7 = (float) r2
            int r8 = r4 + 1
            float r4 = (float) r4
            r10 = 1092616192(0x41200000, float:10.0)
            float r4 = r4 / r10
            float r7 = r7 - r4
            float r7 = r7 * r5
            double r4 = (double) r7
            long r4 = p347qi.a.c(r4)
            goto Ld5
        Ld0:
            r7 = 0
            r11 = r7
            r8 = r4
            r4 = r11
        Ld5:
            r6.setStartDelay(r4)
            r3.add(r6)
            int r13 = r13 + r2
            r4 = r8
            goto La5
        Lde:
            android.animation.AnimatorSet r13 = new android.animation.AnimatorSet
            r13.<init>()
            r13.playTogether(r3)
            r0 = 250(0xfa, double:1.235E-321)
            r13.setDuration(r0)
            android.view.animation.OvershootInterpolator r0 = new android.view.animation.OvershootInterpolator
            float r1 = com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.OVERSCROLL_OVERSHOOT_TENSION
            r0.<init>(r1)
            r13.setInterpolator(r0)
            r13.start()
        Lf8:
            return
    }

    public final void onOptionSelectedToolbar(com.apple.android.music.mediaapi.models.Playlist r6, int r7, java.lang.Integer r8) {
            r5 = this;
            if (r6 != 0) goto L4
            goto L7c
        L4:
            r8 = 2131361917(0x7f0a007d, float:1.83436E38)
            if (r7 != r8) goto L7c
            java.util.Map r7 = r6.getRelationships()
            r8 = 0
            if (r7 == 0) goto L2d
            java.lang.String r0 = "tracks"
            java.lang.Object r7 = r7.get(r0)
            com.apple.android.music.mediaapi.models.internals.Relationship r7 = (com.apple.android.music.mediaapi.models.internals.Relationship) r7
            if (r7 == 0) goto L2d
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r7.getEntities()
            if (r7 == 0) goto L2d
            java.lang.Object r7 = p042bi.n.S(r7)
            com.apple.android.music.mediaapi.models.MediaEntity r7 = (com.apple.android.music.mediaapi.models.MediaEntity) r7
            if (r7 == 0) goto L2d
            java.lang.String r7 = r7.getId()
            goto L2e
        L2d:
            r7 = r8
        L2e:
            boolean r0 = r6.isFavoritePlaylist()
            android.os.Bundle r1 = r5.arguments
            r2 = 0
            if (r1 == 0) goto L3e
            java.lang.String r3 = "intent_key_is_playlist_public"
            boolean r1 = r1.getBoolean(r3, r2)
            goto L3f
        L3e:
            r1 = r2
        L3f:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r6.getLibraryAttributes()
            if (r3 == 0) goto L4d
            boolean r3 = r3.isPublic()
            r4 = 1
            if (r3 != r4) goto L4d
            goto L4e
        L4d:
            r4 = r2
        L4e:
            r1 = r1 | r4
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            if (r0 == 0) goto L63
            java.lang.String r0 = "ARGS_METRICS_TARGET_ID"
            if (r1 == 0) goto L5e
            r3.putString(r0, r7)
            goto L63
        L5e:
            java.lang.String r7 = "FavoriteSongs"
            r3.putString(r0, r7)
        L63:
            e.i r7 = r5.context
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.ACTION_SHEET
            java.lang.String r4 = r6.getId()
            com.apple.android.music.metrics.b.v(r7, r0, r1, r4, r8)
            o7.E r7 = r5.playlistPageViewController
            android.view.View r8 = new android.view.View
            e.i r5 = r5.context
            r8.<init>(r5)
            r7.q(r6, r8, r2, r3)
        L7c:
            return
    }

    @Override // Ha.a
    public void onPlayNextItemActionSwiped(com.apple.android.music.mediaapi.models.MediaEntity r3, int r4) {
            r2 = this;
            if (r3 == 0) goto L5
            r3.getTitle()
        L5:
            if (r3 == 0) goto La
            r3.getId()
        La:
            if (r3 == 0) goto Lf
            r3.getPersistentId()
        Lf:
            if (r3 == 0) goto L1b
            com.apple.android.music.mediaapi.models.Playlist r0 = r2.playlist
            if (r0 == 0) goto L1b
            o7.E r1 = r2.playlistPageViewController
            r1.e0(r3, r0)
            goto L1e
        L1b:
            r2.postError()
        L1e:
            r2.putBackSwipedItem(r4)
            return
    }

    public final void pauseMotion() {
            r0 = this;
            Y7.b r0 = r0.mMotionMgrRegistry
            r0.c()
            return
    }

    public final void restartMotion() {
            r1 = this;
            com.airbnb.epoxy.M r0 = r1.mVisibilityTracker
            r0.b()
            com.airbnb.epoxy.M r1 = r1.mVisibilityTracker
            r0 = 1
            r1.d(r0)
            return
    }

    public final void setHasNoSearchResults(boolean r1) {
            r0 = this;
            r0.hasNoSearchResults = r1
            return
    }

    public final void setHeaderAnimating(boolean r1) {
            r0 = this;
            r0.isHeaderAnimating = r1
            return
    }

    public final void setHeaderExpanded(boolean r1) {
            r0 = this;
            r0.isHeaderExpanded = r1
            return
    }

    public final void setInSearchMode(boolean r1) {
            r0 = this;
            r0.isInSearchMode = r1
            return
    }

    public final void setLoadingMoreSearchResults(boolean r1) {
            r0 = this;
            r0.isLoadingMoreSearchResults = r1
            return
    }

    public final void setPageData(com.apple.android.music.mediaapi.repository.MediaApiResponse r1) {
            r0 = this;
            r0.pageData = r1
            return
    }

    public final void setPlaylist(com.apple.android.music.mediaapi.models.Playlist r1) {
            r0 = this;
            r0.playlist = r1
            return
    }

    public final void setSoftKeyboardVisibleHeight(int r1) {
            r0 = this;
            r0.softKeyboardVisibleHeight = r1
            return
    }

    public final void setSuggestedItems$app_fuseRelease(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r1) {
            r0 = this;
            r0.suggestedItems = r1
            return
    }

    public final void shareItem(android.content.Context r9, com.apple.android.music.model.CollectionItemView r10, java.lang.String r11) {
            r8 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "shareTitle"
            kotlin.jvm.internal.l.g(r11, r0)
            com.apple.android.music.metrics.b r0 = com.apple.android.music.metrics.b.INSTANCE
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            java.lang.String r0 = com.apple.android.music.metrics.b.q(r10)
            java.lang.String r1 = "kind"
            r7.put(r1, r0)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SHARE
            java.lang.String r4 = r10.getId()
            r5 = 0
            r6 = 0
            r1 = r9
            com.apple.android.music.metrics.b.t(r1, r2, r3, r4, r5, r6, r7)
            o7.E r8 = r8.playlistPageViewController
            r9 = 0
            r8.j0(r1, r10, r11, r9)
            return
    }
}
